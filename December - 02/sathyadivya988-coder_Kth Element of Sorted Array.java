import java.util.*;
class SortedArray{
public int KOfSortedArray(int a[],int n,int b[],int m,int k){
int[] c=new int[n+m];
 int i=n-1;
 int j=m-1;
int l=n+m-1;
while(i>=0 && j>=0){
if(a[i]>b[j]){
c[l]=a[i];
i--;
}else{
c[l]=b[j];
j--;
}
l--;
}
while(i>=0){
c[l]=a[i];
i--;
l--;
}
while(j>=0){
c[l]=b[j];
j--;
l--;
}
return c[k-1];
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int m=sc.nextInt();
int k=sc.nextInt();
int[] a=new int[n];
int[] b=new int[m];
for(int c=0;c<n;c++){
a[c]=sc.nextInt();
}
for(int d=0;d<m;d++){
b[d]=sc.nextInt();
}
SortedArray obj=new SortedArray();
System.out.print(obj.KOfSortedArray(a,n,b,m,k));
}}


