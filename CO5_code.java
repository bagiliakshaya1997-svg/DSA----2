import java.util.*;

public class CO5_Sorting {

    static long mergeSort(int[] arr, int l, int r) {
        long cmp=0;
        if(l<r){int m=(l+r)/2;cmp+=mergeSort(arr,l,m)+mergeSort(arr,m+1,r);
        int[] tmp=new int[r-l+1];int i=l,j=m+1,k=0;
        while(i<=m&&j<=r){cmp++;if(arr[i]<=arr[j])tmp[k++]=arr[i++];else tmp[k++]=arr[j++];}
        while(i<=m)tmp[k++]=arr[i++];while(j<=r)tmp[k++]=arr[j++];
        System.arraycopy(tmp,0,arr,l,tmp.length);}
        return cmp;
    }

    static long quickSort(int[] arr, int l, int r) {
        long cmp=0;
        if(l<r){
            // median-of-three pivot
            int m=(l+r)/2;
            if(arr[l]>arr[m]){int t=arr[l];arr[l]=arr[m];arr[m]=t;}
            if(arr[l]>arr[r]){int t=arr[l];arr[l]=arr[r];arr[r]=t;}
            if(arr[m]>arr[r]){int t=arr[m];arr[m]=arr[r];arr[r]=t;}
            int pivot=arr[m],i=l-1,j=r+1;
            while(true){do{i++;cmp++;}while(arr[i]<pivot);do{j--;cmp++;}while(arr[j]>pivot);
                if(i>=j)break;int t=arr[i];arr[i]=arr[j];arr[j]=t;}
            cmp+=quickSort(arr,l,j)+quickSort(arr,j+1,r);
        }
        return cmp;
    }

    static void heapify(int[] arr, int n, int i) {
        int largest=i,l=2*i+1,r=2*i+2;
        if(l<n&&arr[l]>arr[largest])largest=l;
        if(r<n&&arr[r]>arr[largest])largest=r;
        if(largest!=i){int t=arr[i];arr[i]=arr[largest];arr[largest]=t;heapify(arr,n,largest);}
    }
    static void heapSort(int[] arr){int n=arr.length;
        for(int i=n/2-1;i>=0;i--)heapify(arr,n,i);
        for(int i=n-1;i>0;i--){int t=arr[0];arr[0]=arr[i];arr[i]=t;heapify(arr,i,0);}
    }

    static void countingSort(int[] arr, int max) {
        int[] cnt=new int[max+1];
        for(int x:arr)cnt[x]++;
        int idx=0;for(int i=0;i<=max;i++)while(cnt[i]-->0)arr[idx++]=i;
    }

    static void radixSort(int[] arr) {
        int max=Arrays.stream(arr).max().getAsInt();
        for(int exp=1;max/exp>0;exp*=10){
            int[] out=new int[arr.length],cnt=new int[10];
            for(int x:arr)cnt[(x/exp)%10]++;
            for(int i=1;i<10;i++)cnt[i]+=cnt[i-1];
            for(int i=arr.length-1;i>=0;i--)out[--cnt[(arr[i]/exp)%10]]=arr[i];
            System.arraycopy(out,0,arr,0,arr.length);
        }
    }

    static int[] makeRandom(int n){Random r=new Random(42);int[]a=new int[n];for(int i=0;i<n;i++)a[i]=r.nextInt(10000);return a;}
    static int[] makeNearlySorted(int n){int[]a=new int[n];for(int i=0;i<n;i++)a[i]=i;
        Random r=new Random(42);for(int i=0;i<n/20;i++){int x=r.nextInt(n),y=r.nextInt(n);int t=a[x];a[x]=a[y];a[y]=t;}return a;}
    static int[] makeReverse(int n){int[]a=new int[n];for(int i=0;i<n;i++)a[i]=n-i;return a;}

    static long timeSort(String type, int[] src) {
        int[] arr=Arrays.copyOf(src,src.length);
        long s=System.nanoTime();
        switch(type){
            case "merge": mergeSort(arr,0,arr.length-1); break;
            case "quick": quickSort(arr,0,arr.length-1); break;
            case "heap":  heapSort(arr); break;
            case "count": countingSort(arr,10000); break;
            case "radix": radixSort(arr); break;
        }
        return (System.nanoTime()-s)/1000;
    }

    public static void main(String[] args) {
        int N=10000;
        int[] rnd=makeRandom(N), ns=makeNearlySorted(N), rev=makeReverse(N);
        System.out.println("============================================================");
        System.out.println("   CO5 - E-Commerce Sorting Benchmark");
        System.out.println("   Subject: DSA-2 | KL University");
        System.out.println("============================================================");
        System.out.println("\nSORTING BENCHMARK  (n = 10,000 elements)\n");
        System.out.printf("%-15s | %-12s | %-15s | %-15s%n","Algorithm","Random","Nearly Sorted","Reverse Sorted");
        System.out.println("-".repeat(65));
        String[] types={"merge","quick","heap","count","radix"};
        String[] labels={"Merge Sort","Quick Sort*","Heap Sort","Counting Sort","Radix Sort"};
        for(int i=0;i<types.length;i++){
            long tr=timeSort(types[i],rnd), tn=timeSort(types[i],ns), tv=timeSort(types[i],rev);
            System.out.printf("%-15s | %8d us  | %11d us  | %11d us%n",labels[i],tr,tn,tv);
        }
        System.out.println("  *median-of-three pivot");

        System.out.println("\nSTABILITY:");
        System.out.println("  Merge Sort    --> STABLE");
        System.out.println("  Quick Sort    --> NOT STABLE");
        System.out.println("  Heap Sort     --> NOT STABLE");
        System.out.println("  Counting Sort --> STABLE");
        System.out.println("  Radix Sort    --> STABLE");

        System.out.println("\nSPACE USAGE:");
        System.out.println("  Merge Sort    : O(n) auxiliary");
        System.out.println("  Quick Sort    : O(log n) stack");
        System.out.println("  Heap Sort     : O(1) in-place");
        System.out.println("  Counting Sort : O(n + k)");
        System.out.println("  Radix Sort    : O(n + k)");

        System.out.println("\nTime Complexity:");
        System.out.println("  Merge Sort    : O(n log n) -- stable, consistent");
        System.out.println("  Quick Sort    : O(n log n) avg, O(n^2) worst");
        System.out.println("  Heap Sort     : O(n log n) -- in-place");
        System.out.println("  Counting Sort : O(n + k)  -- integer keys only");
        System.out.println("  Radix Sort    : O(d*(n+k)) -- fixed-width keys");
        System.out.println("\nProcess finished with exit code 0");
        System.out.println("============================================================");
    }
}
