/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package gui;

import adapter.CombattantsAdapter;
import factory.CombattantFactory;
import factory.JeuFactory;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import model.*;
import proxy.ProxyGrille;
import strategy.*;

/**
 * Contrôleur et lanceur graphique principal de l'application Swing.
 * Affiche la fenêtre de paramétrage (ConfigJeu), initialise la partie via les factories,
 * et ouvre la fenêtre principale omnisciente ainsi qu'une fenêtre individuelle filtrée
 * par ProxyGrille pour chaque joueur humain.
 *
 * @author pawlus
 */
public class Gui {

    private static final List<JFrame> fenetresActives = new ArrayList<>();

    private static model.Action[] creerActionsPour(Combattant c) {
        int delai = ConfigJeu.getInstance().getDelaiBombe();
        return new model.Action[]{
            new Deplacement(Orientation.NORD),
            new Deplacement(Orientation.SUD),
            new Deplacement(Orientation.EST),
            new Deplacement(Orientation.OUEST),

            new Tirer(Direction.HORIZONTAL),
            new Tirer(Direction.VERTICAL),

            new Poser(Orientation.NORD, new Bombe(delai, c, false, 0, 0)),
            new Poser(Orientation.NORD_EST, new Bombe(delai, c, false, 0, 0)),
            new Poser(Orientation.EST, new Bombe(delai, c, false, 0, 0)),
            new Poser(Orientation.SUD_EST, new Bombe(delai, c, false, 0, 0)),
            new Poser(Orientation.SUD, new Bombe(delai, c, false, 0, 0)),
            new Poser(Orientation.SUD_OUEST, new Bombe(delai, c, false, 0, 0)),
            new Poser(Orientation.OUEST, new Bombe(delai, c, false, 0, 0)),
            new Poser(Orientation.NORD_OUEST, new Bombe(delai, c, false, 0, 0)),

            new Poser(Orientation.NORD, new Mine(c, false, 0, 0)),
            new Poser(Orientation.NORD_EST, new Mine(c, false, 0, 0)),
            new Poser(Orientation.EST, new Mine(c, false, 0, 0)),
            new Poser(Orientation.SUD_EST, new Mine(c, false, 0, 0)),
            new Poser(Orientation.SUD, new Mine(c, false, 0, 0)),
            new Poser(Orientation.SUD_OUEST, new Mine(c, false, 0, 0)),
            new Poser(Orientation.OUEST, new Mine(c, false, 0, 0)),
            new Poser(Orientation.NORD_OUEST, new Mine(c, false, 0, 0)),

            new ActiverBouclier(),
            new PasserLeTour()
        };
    }

    /**
     * Affiche la fenêtre de paramétrage dédiée (Singleton ConfigJeu) avant de commencer
     * ou lorsqu'on clique sur Recommencer.
     */
    private static void ouvrirDialogueConfigEtLancer(Component parent) {
        ConfigJeu config = ConfigJeu.getInstance();

        JSpinner spinHumains = new JSpinner(new SpinnerNumberModel(config.getNbJoueursHumains(), 0, 6, 1));
        JSpinner spinIA = new JSpinner(new SpinnerNumberModel(config.getNbJoueursIA(), 0, 8, 1));
        JSpinner spinTaille = new JSpinner(new SpinnerNumberModel(config.getTaillePlateau(), 5, 20, 1));
        JSpinner spinEnergie = new JSpinner(new SpinnerNumberModel(config.getEnergieInitiale(), 20, 500, 10));
        JSpinner spinPortee = new JSpinner(new SpinnerNumberModel(config.getPorteeTir(), 1, 10, 1));
        JSpinner spinDelai = new JSpinner(new SpinnerNumberModel(config.getDelaiBombe(), 1, 10, 1));
        JSpinner spinDegatsMine = new JSpinner(new SpinnerNumberModel(config.getDegatsMine(), 5, 100, 5));
        JSpinner spinDegatsBombe = new JSpinner(new SpinnerNumberModel(config.getDegatsBombe(), 5, 100, 5));
        JComboBox<Ordre> comboOrdre = new JComboBox<>(Ordre.values());
        comboOrdre.setSelectedItem(config.getOrdreDeJeu());
        JComboBox<Visibilitee> comboVisibilite = new JComboBox<>(Visibilitee.values());
        comboVisibilite.setSelectedItem(config.getVisibiliteExplosifs());

        JPanel form = new JPanel(new GridLayout(10, 2, 8, 6));
        form.add(new JLabel("Nombre de joueurs Humains :"));
        form.add(spinHumains);
        form.add(new JLabel("Nombre de joueurs IA (Robots) :"));
        form.add(spinIA);
        form.add(new JLabel("Taille de la grille :"));
        form.add(spinTaille);
        form.add(new JLabel("Énergie initiale :"));
        form.add(spinEnergie);
        form.add(new JLabel("Portée des tirs :"));
        form.add(spinPortee);
        form.add(new JLabel("Délai des bombes (tours) :"));
        form.add(spinDelai);
        form.add(new JLabel("Dégâts d'une mine :"));
        form.add(spinDegatsMine);
        form.add(new JLabel("Dégâts d'une bombe :"));
        form.add(spinDegatsBombe);
        form.add(new JLabel("Ordre des tours :"));
        form.add(comboOrdre);
        form.add(new JLabel("Visibilité des explosifs :"));
        form.add(comboVisibilite);

        int res = JOptionPane.showConfirmDialog(
                parent,
                form,
                "Configuration de la partie (ConfigJeu)",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (res == JOptionPane.OK_OPTION) {
            int nbH = (Integer) spinHumains.getValue();
            int nbIA = (Integer) spinIA.getValue();
            if (nbH + nbIA < 2) {
                JOptionPane.showMessageDialog(parent,
                        "Il faut au moins 2 combattants au total (Humains + IA). Ajout automatique d'un Robot.",
                        "Information", JOptionPane.INFORMATION_MESSAGE);
                nbIA = 2 - nbH;
            }
            config.setNbJoueursHumains(nbH);
            config.setNbJoueursIA(nbIA);
            config.setTaillePlateau((Integer) spinTaille.getValue());
            config.setEnergieInitiale((Integer) spinEnergie.getValue());
            config.setPorteeTir((Integer) spinPortee.getValue());
            config.setDelaiBombe((Integer) spinDelai.getValue());
            config.setDegatsMine((Integer) spinDegatsMine.getValue());
            config.setDegatsBombe((Integer) spinDegatsBombe.getValue());
            config.setOrdreDeJeu((Ordre) comboOrdre.getSelectedItem());
            config.setVisibiliteExplosifs((Visibilitee) comboVisibilite.getSelectedItem());
            lancerNouvellePartie();
        } else if (fenetresActives.isEmpty()) {
            System.exit(0);
        }
    }

    private static void lancerNouvellePartie() {
        for (JFrame f : fenetresActives) {
            f.dispose();
        }
        fenetresActives.clear();

        ConfigJeu config = ConfigJeu.getInstance();
        int nbH = config.getNbJoueursHumains();
        int nbIA = config.getNbJoueursIA();

        List<Combattant> listeJoueurs = new ArrayList<>();
        List<Combattant> humains = new ArrayList<>();
        Map<Combattant, StrategieCombattant> strategies = new HashMap<>();

        // Création des joueurs humains via CombattantFactory
        for (int i = 1; i <= nbH; i++) {
            Combattant h = CombattantFactory.creerEquilibre("J" + i);
            listeJoueurs.add(h);
            humains.add(h);
        }

        // Création des joueurs IA (Robots) avec alternance des profils et des 3 stratégies
        for (int i = 1; i <= nbIA; i++) {
            Combattant bot;
            StrategieCombattant strat;
            switch ((i - 1) % 3) {
                case 0 -> {
                    bot = CombattantFactory.creerTireur("Bot" + i);
                    strat = new StrategieOffensive(bot);
                }
                case 1 -> {
                    bot = CombattantFactory.creerTank("Bot" + i);
                    strat = new StrategieSurvie(bot);
                }
                default -> {
                    bot = CombattantFactory.creerArtificier("Bot" + i);
                    strat = new StrategieAleatoire();
                }
            }
            listeJoueurs.add(bot);
            strategies.put(bot, strat);
        }

        Combattant[] joueurs = listeJoueurs.toArray(new Combattant[0]);

        // Création et initialisation du jeu via JeuFactory
        Jeu jeu = JeuFactory.creerAleatoire(config, joueurs);
        jeu.init();

        // Création d'un ProxyGrille par combattant (conformément au sujet page 4-5)
        Map<Combattant, ProxyGrille> proxies = new HashMap<>();
        for (Combattant c : joueurs) {
            proxies.put(c, new ProxyGrille(jeu.getPlateau(), c));
        }

        // 1. FENÊTRE PRINCIPALE (Vue omnisciente + JTable avec CombattantsAdapter)
        JFrame framePrincipale = new JFrame("Fenêtre Principale (Omnisciente)");
        JPanel panelPrincipal = new JPanel(new BorderLayout(8, 8));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JLabel lblTour = new JLabel("Tour actuel : " + jeu.getCourrant().getNom(), SwingConstants.CENTER);
        lblTour.setFont(new Font("SansSerif", Font.BOLD, 15));

        JButton btnTourRobot = new JButton("Tour suivant (Robot) ▶");
        btnTourRobot.addActionListener(e -> {
            Combattant courant = jeu.getCourrant();
            if (!jeu.estFini() && strategies.containsKey(courant)) {
                model.Action actionBot = strategies.get(courant).choisirAction(proxies.get(courant));
                jeu.tour(courant, actionBot);
            }
        });

        JButton btnRecommencer = new JButton("Recommencer (Config) ↻");
        btnRecommencer.addActionListener(e -> ouvrirDialogueConfigEtLancer(framePrincipale));

        JPanel panelBoutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 2));
        panelBoutons.add(btnTourRobot);
        panelBoutons.add(btnRecommencer);

        JPanel panelHaut = new JPanel(new BorderLayout(4, 4));
        panelHaut.add(lblTour, BorderLayout.NORTH);
        panelHaut.add(panelBoutons, BorderLayout.SOUTH);

        jeu.ajoutEcouteur(source -> {
            if (jeu.estFini()) {
                String gagnant = jeu.getVivants().getCombattantsVivants().isEmpty()
                        ? "Aucun survivant"
                        : jeu.getVivants().getCombattantsVivants().get(0).getNom();
                lblTour.setText("🏆 Partie terminée ! Gagnant : " + gagnant);
                btnTourRobot.setEnabled(false);
            } else {
                lblTour.setText("Tour actuel : " + jeu.getCourrant().getNom());
                btnTourRobot.setEnabled(strategies.containsKey(jeu.getCourrant()));
            }
        });
        btnTourRobot.setEnabled(strategies.containsKey(jeu.getCourrant()));

        JTable tableCombattants = new JTable(new CombattantsAdapter(jeu.getVivants(), jeu));
        JScrollPane scrollTable = new JScrollPane(tableCombattants);
        scrollTable.setPreferredSize(new Dimension(420, 90));

        panelPrincipal.add(panelHaut, BorderLayout.NORTH);
        panelPrincipal.add(new VueGrille(jeu.getPlateau()), BorderLayout.CENTER);
        panelPrincipal.add(scrollTable, BorderLayout.SOUTH);

        framePrincipale.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        framePrincipale.add(panelPrincipal);
        framePrincipale.pack();
        framePrincipale.setLocation(20, 30);
        framePrincipale.setVisible(true);
        fenetresActives.add(framePrincipale);

        // 2. FENÊTRES DES JOUEURS HUMAINS (chacune utilise le ProxyGrille du joueur)
        int offsetX = 480;
        for (Combattant humain : humains) {
            JFrame frameJoueur = new JFrame("Vue Joueur - " + humain.getNom());
            JPanel panelJoueurRoot = new JPanel(new BorderLayout(6, 6));
            panelJoueurRoot.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

            JLabel lblStatutTourJoueur = new JLabel("", SwingConstants.CENTER);
            lblStatutTourJoueur.setFont(new Font("SansSerif", Font.BOLD, 14));
            lblStatutTourJoueur.setOpaque(true);
            lblStatutTourJoueur.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

            Runnable majBandeauJoueur = () -> {
                if (jeu.estFini()) {
                    lblStatutTourJoueur.setText("Partie terminée");
                    lblStatutTourJoueur.setBackground(new Color(224, 224, 224));
                    lblStatutTourJoueur.setForeground(Color.DARK_GRAY);
                } else if (humain.getEtat() == Statut.MORT) {
                    lblStatutTourJoueur.setText("💀 Vous êtes éliminé (Tour de " + jeu.getCourrant().getNom() + ")");
                    lblStatutTourJoueur.setBackground(new Color(255, 205, 210));
                    lblStatutTourJoueur.setForeground(new Color(183, 28, 28));
                } else if (jeu.getCourrant() == humain) {
                    lblStatutTourJoueur.setText("🟢 C'EST VOTRE TOUR (" + humain.getNom() + ") ! Choisissez une action");
                    lblStatutTourJoueur.setBackground(new Color(200, 230, 201));
                    lblStatutTourJoueur.setForeground(new Color(27, 94, 32));
                } else {
                    lblStatutTourJoueur.setText("⏳ En attente... Tour de : " + jeu.getCourrant().getNom());
                    lblStatutTourJoueur.setBackground(new Color(255, 249, 196));
                    lblStatutTourJoueur.setForeground(new Color(120, 90, 0));
                }
            };
            majBandeauJoueur.run();
            jeu.ajoutEcouteur(source -> majBandeauJoueur.run());

            JPanel paneG = new JPanel();
            paneG.setLayout(new BoxLayout(paneG, BoxLayout.Y_AXIS));
            paneG.add(new VueGrille(proxies.get(humain)));
            paneG.add(new VueInventaire(humain));

            JTable tableJoueursVue = new JTable(new CombattantsAdapter(jeu.getVivants(), jeu));
            JScrollPane scrollTableJoueur = new JScrollPane(tableJoueursVue);
            scrollTableJoueur.setBorder(BorderFactory.createTitledBorder("État de tous les combattants"));
            scrollTableJoueur.setPreferredSize(new Dimension(640, 100));

            JPanel paneCentre = new JPanel();
            paneCentre.add(paneG);
            VueActionsPossibles vueActions = new VueActionsPossibles(creerActionsPour(humain), humain, jeu);
            vueActions.setPreferredSize(new Dimension(260, 430));
            paneCentre.add(vueActions);

            panelJoueurRoot.add(lblStatutTourJoueur, BorderLayout.NORTH);
            panelJoueurRoot.add(paneCentre, BorderLayout.CENTER);
            panelJoueurRoot.add(scrollTableJoueur, BorderLayout.SOUTH);

            frameJoueur.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frameJoueur.add(panelJoueurRoot);
            frameJoueur.setResizable(false);
            frameJoueur.pack();
            frameJoueur.setLocation(offsetX, 30);
            frameJoueur.setVisible(true);
            fenetresActives.add(frameJoueur);
            offsetX += 220;
        }
    }

    public static void lancer() {
        SwingUtilities.invokeLater(() -> ouvrirDialogueConfigEtLancer(null));
    }

    public static void main(String[] args) {
        lancer();
    }
}
