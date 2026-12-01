import java.util.Random;

public class Bubble{
	static int BubbleSort(int[] array, int size){
        int count=0;
		for(int i=0; i<size-1; i++){
            count++;
            for(int j=0; j<size-1-i; j++){
                count += 2;
                if(array[j]>array[j+1]){
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    count += 3;
                }
            }
        }
        return count;
	}

    static int BubbleSort_optimized(int[] array, int size){
        int count=0;
		for(int i=0; i<size-1; i++){
            count++;
            boolean swapped = false;
            count++;
            for(int j=0; j<size-1-i; j++){
                count += 2;
                if(array[j]>array[j+1]){
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                    swapped = true;
                    count += 4;
                }
            }
            count++;
            if(!swapped){
                count++;
                break;
            }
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
        System.out.println("Unoptimized Bubble sort:");
		System.out.println("Size, Ascending count, Descending count,Random count");

		for(int size=500; size<=10000; size+=500){
			int[] array1 = GenerateAscending(size);
			int[] array2 = GenerateDescending(size);
			int[] array3 = GenerateRandom(size);

			int count1 = BubbleSort(array1, size);
			int count2 = BubbleSort(array2, size);
			int count3 = BubbleSort(array3, size);

			System.out.printf("%-10d %-15d %-15d %-15d%n", size, count1, count2, count3);
	}

      System.out.println("\n\nOptimized Bubble sort:");
      System.out.println("Size, Ascending count, Descending count,Random count");
      for(int size=500; size<=10000; size+=500){
			int[] array1 = GenerateAscending(size);
			int[] array2 = GenerateDescending(size);
			int[] array3 = GenerateRandom(size);

			int count1 = BubbleSort_optimized(array1, size);
			int count2 = BubbleSort_optimized(array2, size);
			int count3 = BubbleSort_optimized(array3, size);

			System.out.printf("%-10d %-15d %-15d %-15d%n", size, count1, count2, count3);
		}
	}
}
