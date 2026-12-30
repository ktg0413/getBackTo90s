// you can put your package information here
package tktest24;
// Taegyun Kim;

// Complete the InsertionSort class below
// The class should have the class constructor and sort() method.
//
// *** hint ***
// When comparing the order of two Person class objects, 
// use the isGreaterThan() method in the Person class to check.
// The isGreaterThan() method will return true, if the person object is
// greater than the person object in the parameter.
// For example, 
// Person p1 = new Person("A");
// Person p2 = new Person("B");
// p1.isGreaterThan(p2) will return false;
// p2.isGreaterThan(p1) will return true;


public class InsertionSort {
    private final Person[] data;

    InsertionSort(Person[] data) {
        this.data = data;
    }

    public void sort() {
        for(int i = 1; i < data.length; i++) {
            Person key = data[i];
            int j = i - 1;
            while( j>=0 && data[j].isGreaterThan(key)){
                data[j+1] = data[j];
                j -= 1;
            }
            data[j+1] = key;
        }
    }


}
