/*Given an array find out the total count of positive ,negative ,and zero
		let A[] = [4,-2,5,0,3,-1,-2,3,5,4,-4,-5,0]*/

class PosOrneg
{
  public static void main(String args[])
{
	int[] A = {4,-2,5,0,3,-1,-2,3,5,4,-4,-5,0};
  	int zcount= 0;
  	int pcount= 0;
  	int ncount= 0;


      for(int i=0; i<A.length; i++)
	{
		if(A[i]>0){
		pcount++;
		}

		else if(A[i]<0){
		ncount++;
		}

		else{
		zcount++;
		}
	}
 		System.out.print(pcount+" ");
		System.out.print(ncount+" ");
		System.out.print(zcount+" ");



}
}