FROM node:22 AS builder
WORKDIR /app
COPY package.json .
RUN npm install
COPY ./src ./src/
COPY ./angular.json ./tsconfig.json ./tsconfig.app.json ./tsconfig.spec.json .
RUN npm run build

FROM nginx:alpine
COPY --from=builder /app/dist/sep-drive/browser/. /usr/share/nginx/html/
EXPOSE 80
