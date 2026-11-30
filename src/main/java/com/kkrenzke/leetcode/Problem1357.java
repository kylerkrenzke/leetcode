package com.kkrenzke.leetcode;

import java.util.HashMap;
import java.util.Map;
class Problem1357 {
    static class Cashier {
        private final int n;
        private final int discount;
        private final Map<Integer, Integer> prices;
        private int customersSeen;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            this.prices = new HashMap<>();
            for (int i = 0; i < products.length; i++) {
                this.prices.put(products[i], prices[i]);
            }
            this.customersSeen = 0;
        }

        public double getBill(int[] product, int[] amount) {
            double total = 0;
            for (int i = 0; i < product.length; i++) {
                total += prices.get(product[i]) * amount[i];
            }
            if (++customersSeen % n == 0) {
                total *= ((100 - discount) / 100.0);
            }
            return total;
        }
    }
}

