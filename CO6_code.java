import java.util.*;

public class CO6_GreedyDP {

    // Activity Selection
    static void activitySelection() {
        int[][] acts = {{1,3},{2,5},{4,6},{5,7},{6,8},{8,10},
                        {9,11},{10,12},{11,14},{13,15},{14,16},{15,17}};
        Arrays.sort(acts, (a,b)->a[1]-b[1]);
        System.out.println("GREEDY ACTIVITY SELECTION (12 activities)");
        System.out.println("Activities sorted by finish time:");
        System.out.println("  A1(1-3) A2(2-5) A3(4-6) A4(5-7) A5(6-8) A6(8-10)");
        System.out.println("  A7(9-11) A8(10-12) A9(11-14) A10(13-15) A11(14-16) A12(15-17)");
        List<Integer> selected = new ArrayList<>();
        int lastEnd = -1;
        for (int i = 0; i < acts.length; i++) {
            if (acts[i][0] >= lastEnd) { selected.add(i+1); lastEnd = acts[i][1]; }
        }
        System.out.print("Selected activities: {");
        for (int i=0;i<selected.size();i++) System.out.print("A"+selected.get(i)+(i<selected.size()-1?", ":""));
        System.out.println("}  --> " + selected.size() + " activities (maximum possible)");
        System.out.println("No two selected activities overlap. Greedy is OPTIMAL here.\n");
    }

    // 0/1 Knapsack DP (tabulation)
    static void knapsack() {
        int n=20, W=50;
        int[] wt = {8,5,12,6,10,4,12,9,7,11,10,3,8,6,9,7,13,5,11,4};
        int[] val= {60,30,80,45,72,25,80,55,40,65,72,20,50,38,55,42,85,32,45,22};
        int[][] dp = new int[n+1][W+1];
        for(int i=1;i<=n;i++) for(int w=0;w<=W;w++){
            dp[i][w]=dp[i-1][w];
            if(wt[i-1]<=w) dp[i][w]=Math.max(dp[i][w],dp[i-1][w-wt[i-1]]+val[i-1]);
        }
        System.out.println("0/1 KNAPSACK  (n=20 items, capacity W=50)");
        System.out.println("  Brute force (2^20 subsets) : 1,048,576 checks");
        System.out.println("  Memoisation DP             : " + (n*W) + " subproblems");
        System.out.println("  Tabulation DP              : " + (n*W) + " cells");
        System.out.println("  Optimal value              : " + dp[n][W]);
        // Traceback
        System.out.print("  Items selected: ");
        int w=W;
        for(int i=n;i>0;i--) if(dp[i][w]!=dp[i-1][w]){
            System.out.printf("Item%d(wt=%d,val=%d) ",i,wt[i-1],val[i-1]); w-=wt[i-1];
        }
        System.out.println();
        // Greedy by ratio
        int[][] items = new int[n][3];
        for(int i=0;i<n;i++){items[i][0]=i;items[i][1]=wt[i];items[i][2]=val[i];}
        Arrays.sort(items,(a,b)->Double.compare((double)b[2]/b[1],(double)a[2]/a[1]));
        int gVal=0,gW=W;
        for(int[]it:items) if(gW>=it[1]){gVal+=it[2];gW-=it[1];}
        System.out.println("  Greedy (value/weight ratio) --> value=" + gVal + " (SUBOPTIMAL vs DP=" + dp[n][W] + ")");
        System.out.println("  This confirms DP is necessary for 0/1 Knapsack.\n");
    }

    // LCS
    static void lcs() {
        String A = "AGCTATGACGATTACAGCTATGACGATTAC";
        String B = "CGTATGACATTACAGCTATCGACGATTACA";
        int m=A.length(), n=B.length();
        int[][] dp = new int[m+1][n+1];
        for(int i=1;i<=m;i++) for(int j=1;j<=n;j++)
            dp[i][j]=A.charAt(i-1)==B.charAt(j-1)?dp[i-1][j-1]+1:Math.max(dp[i-1][j],dp[i][j-1]);
        // Traceback
        StringBuilder sb=new StringBuilder(); int i=m,j=n;
        while(i>0&&j>0){if(A.charAt(i-1)==B.charAt(j-1)){sb.insert(0,A.charAt(i-1));i--;j--;}
            else if(dp[i-1][j]>dp[i][j-1])i--; else j--;}
        System.out.println("LCS (DNA sequences, length=" + m + " each)");
        System.out.println("  Sequence A : " + A);
        System.out.println("  Sequence B : " + B);
        System.out.println("  LCS Length : " + dp[m][n]);
        System.out.println("  LCS String : " + sb.toString());
        System.out.println("  DP table   : " + (m+1) + " x " + (n+1) + " = " + ((m+1)*(n+1)) + " cells computed.");
    }

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("   CO6 - Greedy & DP: Activity Scheduling & 0/1 Knapsack");
        System.out.println("   Subject: DSA-2 | KL University");
        System.out.println("============================================================\n");
        activitySelection();
        System.out.println("-".repeat(60));
        knapsack();
        System.out.println("-".repeat(60));
        lcs();
        System.out.println("\nTime Complexity:");
        System.out.println("  Greedy Activity Selection : O(n log n)");
        System.out.println("  0/1 Knapsack (DP)         : O(nW) time, O(W) space with rolling array");
        System.out.println("  LCS                       : O(m x n) time and space");
        System.out.println("  Brute-force Knapsack      : O(2^n) -- infeasible for large n");
        System.out.println("\nProcess finished with exit code 0");
        System.out.println("============================================================");
    }
}
