import { createRouter, createWebHistory } from 'vue-router';
import Home from '../views/HomePage.vue';
import Fields from '../views/FieldsList.vue';
import FieldDetail from '../views/FieldDetail.vue';

const routes = [
    {
        path: '/',
        name: 'Home',
        component: Home,
    },
    {
        path: '/fields',
        name: 'Fields',
        component: Fields,
    },
    {
        path: '/fields/:id',
        name: 'FieldDetail',
        component: FieldDetail,
        props: true,
    },
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

export default router;