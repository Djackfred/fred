# METARECALL PARK AI — iOS

Portage iOS du prototype Android METARECALL PARK AI.

## Fonctionnalités reprises
- Interface mobile et carte Leaflet / OpenStreetMap.
- Géolocalisation lorsque l'utilisateur l'autorise.
- Recherche d'adresse Nominatim.
- Publication et consultation des départs via l'API Supabase existante.
- Actualisation automatique des signalements.

## Compilation
Le workflow GitHub Actions `Build METARECALL PARK AI iOS Simulator` génère une application iOS pour simulateur au format ZIP contenant le .app.

## Limites de cette première livraison
- La compilation simulateur ne nécessite pas de compte Apple Developer.
- L'installation sur un iPhone physique et la distribution TestFlight/App Store nécessitent une signature Apple et, pour la distribution, un compte Apple Developer.
- La géolocalisation WebKit et les autorisations doivent être validées sur appareil réel avant diffusion.
- Les notifications push, le fonctionnement en arrière-plan et l'intégration native de ces fonctions ne sont pas inclus dans ce portage initial.
