import java.util.*;
public class k {
    static class item {
        int profit,weight;
        double taken ;
        String name ;

        item(int profit, int weight, String name)
        {
            this.profit = profit;
            this.weight = weight;
            this.name = name;
            this.taken = 0.0;

        }

    }
    void knapsack(item[] items,int capacity) 
    {
        Arrays.sort(items,(a,b)->Double.compare(
        ((double)b.profit/b.weight),
        ((double)a.profit/a.weight)));
        double total_profit = 0.0;
        double total_weight = 0.0;
        for(item curritem:items)
            {
                if(capacity<=0)
                    break;
                double weighttaken = Math.min(curritem.weight,capacity);
                double profitearned = weighttaken*curritem.profit/curritem.weight;
                total_profit +=profitearned;
                total_weight +=weighttaken;
                curritem.taken = weighttaken;
                capacity-=weighttaken;
                System.out.print("total profit"+total_profit+"total weight= "+total_weight);

            }
    }

    public static void main(String[] args) {
        // note input order of weight and profit array should be given in descending order of
        // unit profits i.e. p[i] / w[i] > p[i+1] / w[i+1]
        int capacity = 7;
        item[] items = {
                        new item(10,20,"a"),
                        new item(20,40,"b"),
                        new item(40,80,"c")
                    };
        k k = new k();
        
        k.knapsack(items,capacity);
        System.out.print(items);
    }
}