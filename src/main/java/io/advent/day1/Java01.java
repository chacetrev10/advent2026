package io.advent.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Java01 {
  public static void main(String[] args) throws FileNotFoundException {
    File file = new File("src/main/java/io/advent/day1/ids.txt");
    Scanner scanner = new Scanner(file);
    LinkedHashMap<Integer, Integer> freqMap = new LinkedHashMap<>();
    while(scanner.hasNext()){
      int id = scanner.nextInt();
      int current = freqMap.getOrDefault(id, 0);
      freqMap.put(id, current + 1);
    }

    PriorityQueue<Frequency> pq = new PriorityQueue<>(Comparator.comparingInt(Frequency::seen));
    for(var entry: freqMap.entrySet()){
      pq.offer(new Frequency(entry.getKey(), entry.getValue()));
    }

    int sum = 1;
    for(int i = 0; i < 3; i++){
      sum *= pq.poll().key;
    }

    System.out.println(sum);
  }

  private record Frequency(int key, int seen){}
}

