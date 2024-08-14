import { createRouter, createWebHistory } from 'vue-router';
import Home from '../views/HomePage.vue';
import Fields from '../views/FieldsList.vue';
import FieldDetail from '../views/FieldDetail.vue';
import AddField from "../views/AddField.vue";
import LoginPage from "@/views/LoginPage.vue";
import RegisterPage from "@/views/RegisterPage.vue";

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
    {
        path: '/fields/add-field',
        name: 'AddField',
        component: AddField
    },
    {
        path: "/login",
        component: LoginPage
    },
    {
        path: "/register",
        component: RegisterPage
    }
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

export default router;