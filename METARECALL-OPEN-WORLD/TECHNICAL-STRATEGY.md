# METARECALL OPEN WORLD — stratégie technique de production

## Vision produit
Créer un jeu d'action-aventure original en monde ouvert, à la troisième personne, combinant exploration, conduite, aventure/RPG, activités arcade, simulation légère, survie optionnelle et coopération future. Les références servent à étudier les mécaniques, jamais à copier personnages, cartes, marques, scénarios, interfaces ou ressources protégées.

## Décisions validées
- Moteur : Unreal Engine 5.
- Plateformes : PC en premier, mobile ensuite, consoles à terme.
- Architecture : C++ pour les systèmes stables, Blueprints pour les contenus et l'itération.
- Projet séparé du prototype web Three.js ; le prototype reste une vitrine jouable et un banc d'essai.
- Première livraison : vertical slice PC, petite zone finie, pas une carte gigantesque vide.

## Architecture cible

### Runtime
- GameInstance : services de session et initialisation.
- GameMode / PlayerController : règles de partie et orchestration locale.
- Character : locomotion, caméra, interaction, état de déplacement.
- Interaction Interface : portes, objets, véhicules, terminaux et PNJ.
- Vehicle Framework : possession et sortie des véhicules, Chaos Vehicles.
- World subsystem : streaming, événements locaux et points d'intérêt.
- SaveGame : version de schéma, position, inventaire, missions, propriétés.
- UI : HUD, inventaire, carte, menus et accessibilité.

### Monde
- World Partition pour cellules et streaming à distance.
- Data Layers pour variantes jour/nuit, événements et quartiers.
- Level Instances pour intérieurs réutilisables et bâtiments modulaires.
- HLOD / Nanite / Lumen selon plateforme et budget de performance.
- PCG pour végétation et accessoires, avec règles de gameplay séparées des éléments décoratifs.
- Navigation Invoker / NavMesh pour IA locale.
- Zones de densité : centre-ville, périphérie, campagne, forêt, relief et littoral.

### Locomotion
Développer une machine d'états explicite :
1. Marche, course, sprint, accroupissement, saut et chute.
2. Escalade et franchissement contextualisés.
3. Nage de surface et plongée.
4. Glissade / roulade / esquive selon équipement.
5. Conduite : voiture, moto, vélo, utilitaire.
6. Navigation nautique et aérienne dans des versions ultérieures.
7. Grappin, vol ou capacités extraordinaires uniquement si cohérents avec l'univers.

Les mouvements doivent avoir animations, transitions, collisions, contrôle caméra, réglages d'accessibilité et paramètres de gameplay partagés. Ne pas activer tous les modes à la fois : livrer par familles validées.

### Gameplay
- Interaction contextuelle prioritaire (porte, siège conducteur, objet, PNJ).
- Missions principales et secondaires pilotées par données.
- Inventaire, équipement, monnaie et progression persistés.
- Combat optionnel modulaire : mêlée, tir, couverture, capacités.
- PNJ : routines simples, perception, réactions, navigation, dialogue.
- Véhicules : accélération, freinage, direction, suspension, dégâts simplifiés.
- Économie et propriété après validation du cœur d'exploration.

### Multiplateforme
- PC : référence de qualité et plateforme de développement.
- Android : profil graphique bas/moyen, contrôles tactiles, streaming et mémoire contraints.
- iOS : prévoir pipeline signé ; construction native C++ iOS nécessite environnement Mac/Xcode.
- Consoles : ne pas engager de build avant acceptation développeur, NDA, SDK et accès aux extensions propriétaires.
- Entrées : clavier/souris, manette et tactile avec Enhanced Input et UI adaptée.
- Sauvegardes compatibles avec versionnage et migration.

## Vertical slice — ordre de réalisation
1. Ouvrir et compiler le projet UE sur Windows avec toolchain C++.
2. Configurer GameMode, personnage jouable, caméra, input et Enhanced Input.
3. Construire un quartier de démonstration compact avec une route, quelques bâtiments et végétation.
4. Ajouter interaction et une maison visitable avec intérieur.
5. Ajouter un véhicule conduisible et transitions entrée/sortie.
6. Ajouter deux PNJ avec navigation et comportement de base.
7. Ajouter une mission courte, inventaire minimal et sauvegarde/rechargement.
8. Profiler PC, corriger collisions, navigation, mémoire et stabilité.
9. Définir profil mobile après mesure réelle sur appareil cible.

## Critères d'acceptation du vertical slice
- Le personnage se déplace avec clavier et manette sans traverser les collisions.
- Les interactions de porte sont fiables et le joueur peut entrer/sortir sans se retrouver coincé.
- Le véhicule peut être pris, conduit, arrêté et quitté.
- Les PNJ naviguent dans le quartier sans rester coincés dans les murs.
- La progression de la mission et la position sont sauvegardées puis restaurées.
- La scène tient le budget de performance mesuré sur la configuration PC de référence.
- Aucun objectif de 60 FPS ou de compatibilité mobile n'est déclaré avant mesures sur appareils.

## Risques et contraintes
- Monde ouvert AAA = production longue, équipe pluridisciplinaire et budget conséquent.
- Les environnements, animations, sons, voix, véhicules et missions exigent des ressources originales ou sous licence.
- Un grand monde dense coûte cher en mémoire, CPU, GPU, streaming et temps de création.
- Mobile doit être une cible de conception dès le départ, mais la parité visuelle PC/mobile n'est pas réaliste.
- Les consoles exigent inscription développeur et accès SDK propriétaire.
- Render ne sert pas à héberger le runtime 3D Unreal : il peut héberger un site de présentation ou certains services web, pas le jeu client UE rendu en temps réel.

## Situation de cette livraison
Le dépôt contient le premier squelette C++ et ce plan. Le code n'a pas été compilé ni ouvert dans Unreal Editor dans cet environnement. Aucun exécutable, build Android/iOS ou version console n'a été produit. La prochaine étape opérationnelle est l'ouverture et la compilation sur un PC Windows équipé d'Unreal Engine et Visual Studio.
