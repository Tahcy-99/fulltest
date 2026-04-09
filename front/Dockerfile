FROM node:24.13.0-slim AS builder
WORKDIR /app

ARG VITE_BACKEND_URL
ENV VITE_BACKEND_URL=${VITE_BACKEND_URL}

COPY ./simpleboard/package.json ./

RUN npm install ./

COPY ./simpleboard/ ./
RUN npm run build

FROM nginx:alpine


#COPY default.conf /etc/nginx/conf.d/default.conf
COPY --from=builder /app/dist /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]