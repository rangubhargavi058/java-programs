import java.util.*;

public class SolutionExample4{
    public static int[] finalPrices(int[] prices) {
        int n = prices.length;
        int[] answer = Arrays.copyOf(prices, n); // copy original prices
        Stack<Integer> stack = new Stack<>(); // stores indices

        for (int i = 0; i < n; i++) {
            // Pop indices whose price >= current price
            while (!stack.isEmpty() && prices[stack.peek()] >= prices[i]) {
                int idx = stack.pop();
                answer[idx] = prices[idx] - prices[i]; // apply discount
            }
            stack.push(i);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] prices1 = {8, 4, 6, 2, 3};
        System.out.println(Arrays.toString(finalPrices(prices1))); // [4, 2, 4, 2, 3]

        int[] prices2 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(finalPrices(prices2))); // [1, 2, 3, 4, 5]

        int[] prices3 = {10, 1, 1, 6};
        System.out.println(Arrays.toString(finalPrices(prices3))); // [9, 0, 1, 6]
    }
}