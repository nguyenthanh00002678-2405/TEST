public class ArrayUtils {

    public static <T> void swap(T[] array, int i, int j){
        T a = array[i];
        array[i] = array[j];
        array[j] = a;
    }
    public static <T extends Comparable<T>> void sort(T[] array){
        for (int i = 0; i < array.length; i++){
            for (int j = 0; j < array.length - 1; j++){
                if (array[i].compareTo(array[j]) < 0) {
                    swap(array, i, j);
                }
            }
        }
    }
}
