import java.util.*;
class Question1{
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(90);
        marks.add(80);
        marks.add(85);
        marks.add(50);
        marks.add(70);
        marks.add(2,40);
        marks.set(1,100);
        marks.remove(1);
        marks.remove(Integer.valueOf(50));
        System.out.println("size: "+marks.size());
        System.out.println("Does 20 exist in marks: "+marks.contains(20));
        System.out.println("ele at index 2: "+marks.get(2));
        System.out.println("Normmarks for loop: ");
        for(int i=0;i<marks.size();i++){
            System.out.println("element: "+marks.get(i));
        }
        System.out.println("Enhanced for loop: ");
        for(Integer i:marks){
            System.out.println("ele: "+i);
        }
        marks.clear();
        System.out.println("Array list after deletion: "+marks);
    }
}