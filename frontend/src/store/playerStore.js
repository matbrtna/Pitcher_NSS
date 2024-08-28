import { defineStore } from 'pinia';
import axios from 'axios';

export const usePlayerStore = defineStore('player', {
    state: () => ({
        player: {
            id: null,
            username: '',
            email: ''
        }
    }),
    actions: {
        async fetchPlayerData(playerId) {
            try {
                const response = await axios.get(`/api/players/${playerId}`);
                this.player = response.data;
            } catch (error) {
                console.error('Failed to fetch player data:', error);
            }
        },
        async updatePlayerData() {
            try {
                await axios.put(`/api/players/${this.player.id}`, this.player);
                alert('Player details updated successfully!');
            } catch (error) {
                console.error('Failed to update player data:', error);
                alert('Failed to update player details.');
            }
        }
    }
});