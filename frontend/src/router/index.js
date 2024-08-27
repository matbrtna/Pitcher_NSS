import { createRouter, createWebHistory } from 'vue-router';
import Home from '../views/HomePage.vue';
import Fields from '../views/SportCenterList.vue';
import FieldDetail from '../views/FieldDetail.vue';
import AddField from "../views/AddField.vue";
import SignUpPage from "@/views/SignUpPage.vue";
import SignInPage from "@/views/SignInPage.vue";
import SportCenterDetail from "@/views/SportCenterDetail.vue";

const routes = [
    {
        path: '/',
        name: 'Home',
        component: Home,
    },
    {
        path: '/sport-centers',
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
        path: '/sport-centers/:id',
        name: 'SportCenterDetail',
        component: SportCenterDetail
    },
    {
        path: "/sign-up",
        component: SignUpPage
    },
    {
        path: "/sign-in",
        component: SignInPage
    }
];

const router = createRouter({
    history: createWebHistory(),
    routes,
});

export default router;