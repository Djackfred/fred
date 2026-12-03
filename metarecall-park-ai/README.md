# METARECALL PARK AI

Application Android communautaire de signalement des départs de stationnement, inspirée du principe décrit pour Tupar dans l'article du Bien Public.

## Fonctionnalités présentes dans cette version
- Carte réelle OpenStreetMap avec attribution.
- Géolocalisation Android avec autorisation utilisateur.
- Recherche d'adresse via Nominatim.
- Bouton « Je pars » : publication d'un signalement géolocalisé.
- Consultation des signalements actifs à proximité, actualisés automatiquement.
- Expiration des signalements après 5 minutes et purge côté base de données.
- Aucun compte à créer et aucune publicité.
- Aucun numéro de plaque, modèle de véhicule ou donnée personnelle demandé.

## Architecture
- Android natif : Kotlin + WebViewAssetLoader.
- Carte : Leaflet + tuiles OpenStreetMap.
- API communautaire : Supabase REST.
- Base de données : table parking_departures avec RLS activé et droits limités aux lectures et insertions anonymes.
- Rafraîchissement des signalements toutes les 7 secondes.

## Limites à connaître
- Un signalement indique qu'un conducteur déclare quitter une place ; il ne garantit pas que la place sera encore libre à l'arrivée.
- Le service dépend d'une communauté locale active et d'une connexion Internet.
- Les parkings publics officiels (ex. DiviaPark) ne sont pas encore intégrés.
- Les notifications push natives et le fonctionnement en arrière-plan ne sont pas encore intégrés.
- Le prototype doit être testé sur plusieurs appareils et en conditions réelles avant une diffusion publique.

## Compilation
Le workflow GitHub Actions `Build METARECALL PARK AI APK` génère un APK Android debug téléchargeable dans les artefacts.
