class DynamicArray {

    int[] array;
    int size;
    int capacity;

    public DynamicArray(int capacity) {
        array=new int[capacity];
        this.capacity=capacity;
    }

    public int get(int i) {
        return array[i];
    }

    public void set(int i, int n) {
        array[i]=n;
    }

    public void pushback(int n) {
        if(size==capacity){
            resize();
        }
        array[size]=n;
        size++;
    }

    public int popback() {
        size--;
        return array[size];
    }

    private void resize() {
        
        int[] temp=new int[capacity*2];
        for(int i=0;i<capacity;i++){
            temp[i]=array[i];
        }
        capacity*=2;
        array=temp;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
