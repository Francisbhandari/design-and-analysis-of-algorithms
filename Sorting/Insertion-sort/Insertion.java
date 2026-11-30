import java.util.Random;

public class Insertion{
	static int InsertionSort(int[] array, int size){
		int count = 0;
		for(int i=1; i<size; i++){
			int key = array[i], j = i-1;
			count += 1;

			while(j>=0 && array[j]>key){
				array[j+1] = array[j];
				j--;
				count += 2;
			}
			array[j+1] = key;
			count++;
		}
		return count;
	}

	static int[] GenerateAscending(int size){
		int[] array = new int[size];
		for(int i=0; i<size; i++)
			array[i] = i+1;
		return array;
	}

	static int[] GenerateDescending(int size){
		int[] array = new int[size];
		for(int i=size-1; i>=0; i--)
			array[i] = size-i;
		return array;
	}

	static int[] GenerateRandom(int size){
		int[] array = new int[size];
		Random random = new Random();

		for(int i=0; i<size; i++)
			array[i] = random.nextInt(size) + 1;
		return array;
	}

	public static void main(String[] args){
		System.out.println("Size, Ascending count, Descending count,Random count");

		for(int size=500; size<=10000; size+=500){
			int[] array1 = GenerateAscending(size);
			int[] array2 = GenerateDescending(size);
			int[] array3 = GenerateRandom(size);

			int count1 = InsertionSort(array1, size);
			int count2 = InsertionSort(array2, size);
			int count3 = InsertionSort(array3, size);

			//System.out.println(size + "\t" + count1 + "\t\t" + count2 + "\t\t" + count3);
			System.out.printf("%-10d %-15d %-15d %-15d%n", size, count1, count2, count3);
		}
	}
}
