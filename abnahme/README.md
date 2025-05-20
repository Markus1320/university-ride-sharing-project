# Simulation der Abnahme
 - Ladet gruppe-o-images.tar aus sciebo hier herunter
 - docker compose down
 - docker rmi gruppe-o-frontend:latest gruppe-o-backend:latest gruppe-o-mysql:latest
 - docker load < gruppe-o-docker-images.tar
 - docker compose up
 - Öffnet http://localhost:4200
