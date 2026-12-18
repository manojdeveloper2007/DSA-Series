package problems;

public class Customer {
    public static int maximumWealth(int[][] accounts) {
        int maxx = -1;
        for (int customer = 0; customer < accounts.length;customer++) {
            int sum = 0;
            for (int money = 0;money < accounts[customer].length;money++) {
                sum += accounts[customer][money];
            }

            maxx = Math.max(maxx , sum);
        }

        return maxx;
    }

    public static void main(String[] args) {
        int[][] wealth = {{1,5},{7,3},{3,5}};
        System.out.println(maximumWealth(wealth));
    }
}
