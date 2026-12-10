import java.util.Arrays;
public class Events{
	public static void main(String[] args){
		int ne = 1;
		int arr[][] = {{8,12},{9,10},{12,14},{13,15}};
		for(int i=1; i<arr.length; i++){
			if(arr[i][0]>arr[i-1][1]){
				ne++;
			}
		}
		System.out.println(ne);
	}
}
	
				