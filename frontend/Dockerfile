FROM node:14

WORKDIR /app

COPY package*.json ./

RUN npm install

RUN npm install @vue/cli

RUN npm install primevue primeicons vue-router axios primeflex pinia jwt-decode

RUN npm install -D sass-loader sass

COPY . .

EXPOSE 8080

CMD ["npm", "run", "serve"]
