FROM node:14

WORKDIR /app

COPY package*.json ./

RUN npm install

RUN npm install @vue/cli

RUN npm install primevue primeicons vue-router axios

RUN npm i tailwindcss-primeui

COPY . .

EXPOSE 8080

CMD ["npm", "run", "serve"]
