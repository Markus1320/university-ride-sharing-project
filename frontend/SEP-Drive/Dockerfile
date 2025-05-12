FROM node:22 AS builder
WORKDIR /app
COPY package.json .
RUN npm install
COPY ./src ./src/
COPY ./angular.json ./tsconfig.json ./tsconfig.app.json ./tsconfig.spec.json .
COPY ./src/environments/environment.docker.ts ./src/environments/environment.ts
RUN npm run build

FROM nginx:alpine
COPY ./nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=builder /app/dist/sep-drive/browser/. /usr/share/nginx/html/
EXPOSE 80
