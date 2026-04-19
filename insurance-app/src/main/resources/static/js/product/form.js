function productForm() {
    return {
        type: 'LIFE',
        riders: [],

        addRider() {
            this.riders.push({ name: '', price: 0 });
        },

        removeRider(index) {
            this.riders.splice(index, 1);
        }
    }
}