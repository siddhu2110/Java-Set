package com.set;
import java.util.*;
public class Main {
    public static void main(String[] args) {











    }
}

//==========================================================================================

//        20. Convert Set to Array
//        Set<Integer> set = new HashSet<>(Arrays.asList(5, 10, 15));
//        Integer[] array = set.toArray(new Integer[0]);
//        System.out.println(Arrays.toString(array));

//==========================================================================================

//        19. Clone a Set
//        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2,3));
//        Set<Integer> set2=new HashSet<>(set1);
//        System.out.println("New Set : "+set2);

//==========================================================================================

//        18. Check if Set is Empty
//        Set<Integer> set=new HashSet<>();
//        System.out.println(set.isEmpty());

//==========================================================================================

//        17. Find Size of Set
//        Set<Integer> set=new HashSet<>(Arrays.asList(1,2,3,4));
//        System.out.println(set.size());

//==========================================================================================

//        16. Iterate Set Using Iterator
//        Set<Integer> set=new HashSet<>(Arrays.asList(5,10,15));
//        Iterator<Integer> iterator= set.iterator();
//        System.out.print("Printed Values : ");
//        while (iterator.hasNext()){
//            System.out.print(iterator.next()+" ");
//        }

//==========================================================================================

//        15. Remove All Occurrences of an Element
//        TreeSet<Integer> treeSet=new TreeSet<>(Arrays.asList(10,20,30));
//        treeSet.remove(20);
//        System.out.println(treeSet);

//==========================================================================================

//        14. Check Subset
//        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2));
//        Set<Integer> set2=new HashSet<>(Arrays.asList(1,2,3));
//        if (set2.containsAll(set1)) {
//            System.out.println("A is subset of B");
//        }

//==========================================================================================

//        9. Convert List to Set
//        List<Character> list=new ArrayList<>(Arrays.asList('a','b','c','a','b'));
//        Set<Character> set=new HashSet<>(list);
//        System.out.println(set);

//==========================================================================================

//        8. Convert Set to List
//        Set<Integer> set=new TreeSet<>(Arrays.asList(10,20,30));
//        List<Integer> list=new ArrayList<>(set);
//        System.out.println(list);

//==========================================================================================

//        7. Check if Set Contains All Elements of Another Set
//        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2,3));
//        Set<Integer> set2=new HashSet<>(Arrays.asList(2,3));
//        System.out.println(set1.containsAll(set2));

//==========================================================================================

//        6. Find Difference of Two Sets
//        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2,3,4));
//        Set<Integer> set2=new HashSet<>(Arrays.asList(2,4));
//        Set<Integer> difference=new HashSet<>(set1);
//        difference.removeAll(set2);
//        System.out.println(difference);

//==========================================================================================

//        5. Find Intersection of Two Sets
//        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2,3));
//        Set<Integer> set2=new HashSet<>(Arrays.asList(2,3,4));
//        Set<Integer> intersect=new HashSet<>(set1);
//        intersect.retainAll(set2);
//        System.out.println(intersect);

//==========================================================================================

//        4. Find Union of Two Sets
//        Set<Integer> set1=new HashSet<>(Arrays.asList(1,2,3));
//        Set<Integer> set2=new HashSet<>(Arrays.asList(3,4,5));
//        Set<Integer> union=new HashSet<>(set1);
//        union.addAll(set2);
//        System.out.println(union);

//==========================================================================================

//        3. Check if Two Sets are Equal
//        Set<Integer> set1=new HashSet<>();
//        Set<Integer> set2=new HashSet<>();
//        set1.add(10);
//        set1.add(20);
//        set1.add(30);
//        set2.add(30);
//        set2.add(20);
//        set2.add(10);
//
//        System.out.println(set1.containsAll(set2));

//==========================================================================================

//        2. Find Duplicate Elements in an Array
//        int [] arr={1,2,3,2,4,1,5};
//        Set<Integer> set1=new HashSet<>();
//        Set<Integer> set2=new HashSet<>();
//
//        for (int nums:arr){
//            if(!set1.add(nums)){
//                set2.add(nums);
//            }
//        }
//        System.out.println("Duplicates : "+set2);

//==========================================================================================

//        1. Remove Duplicates from a List using Set
//        Set<Integer> set=new HashSet<>();
//        set.add(10);
//        set.add(20);
//        set.add(10);
//        set.add(30);
//        set.add(20);
//        System.out.println(set);

//==========================================================================================

//        TreeSet<Integer> hs=new TreeSet<>();
//        hs.add(10);
//        hs.add(2);
//        hs.add(85);
//        hs.add(65);
//        hs.add(5);
//        hs.add(5);//no duplicates
//        System.out.println(hs.remove(10));
//        System.out.println(hs.contains(55));
//        System.out.println(hs.first());
//        System.out.println(hs.last());
//        System.out.println(hs.pollFirst());
//        System.out.println(hs.pollLast());
//        System.out.println(hs);
//        System.out.println(hs);
//        System.out.println(hs.subSet(2,85).remove(65));
//        System.out.println(hs);

//======================================================================================================================================



//        29. Reverse a TreeSet
//        TreeSet<Integer> treeSet=new TreeSet<>(Arrays.asList(10,20,30,40));
//        System.out.println("output : "+treeSet.descendingSet());



//======================================================================================================================================

//      22. TreeSet: Remove Largest Element
//        TreeSet<Integer> treeSet=new TreeSet<>(Arrays.asList(20,10,40));
//        System.out.println("output : "+treeSet.last());

//======================================================================================================================================

//      21. TreeSet: Remove Smallest Element
//        TreeSet<Integer> treeSet=new TreeSet<>(Arrays.asList(20,10,40));
//        System.out.println("output : "+treeSet.first());

//======================================================================================================================================

//      13. Get Elements Greater Than X
//        TreeSet<Integer> treeSet =new TreeSet<>(Arrays.asList(30,10,20,40,50));
//        System.out.println("output : "+treeSet.tailSet(30));

//======================================================================================================================================

//      12. Get Elements Less Than X from TreeSet
//        TreeSet<Integer> treeSet =new TreeSet<>(Arrays.asList(30,10,20,40,50));
//        System.out.println("output : "+treeSet.headSet(35));

//======================================================================================================================================

//       11. Find Last Element in TreeSet
//        TreeSet<Integer> treeSet =new TreeSet<>(Arrays.asList(30,10,20));
//        System.out.println("output : "+ treeSet.last());

//======================================================================================================================================

//        10. Find First Element in TreeSet
//        TreeSet<Integer> treeSet =new TreeSet<>(Arrays.asList(30,10,20));
//        System.out.println("output : "+ treeSet.first());
