// You may add your package information here
package tktest21;
// Taegyun Kim

// Put your code in the search() method below
class BSearch {
    int[] data;
    BSearch(int[] d) {
        data = d;
    }

    public int search(int no) {
        return search(no, 0, data.length - 1);
    } // end search(int no)

    public int search(int no, int start, int end) {
        int center = (start + end) / 2;
        if (end < start) {
            return -1;
        }
        // put your code *** BELOW *** to complete
        // this binary search using RECURSION
        // *** hint ***
        // if no is the same as the data in the center, return the center
        // if no is less than the data in the center,
        //     return the result of the search() method with smaller range (from the start to before the center)
        // if no is greater than the data in the center,
        //     return the result of the search() method with smaller range (from the right after the center to the end)


        // *** put your code here ***
        if(no == data[center]) {
            return center;
        } else if(no < data[center]) {
            return search(no, start, center-1);
        } else {
            return search(no, center+1, end);
        }
    } // end search(int no, int start, int end)
} // end class BSearch
