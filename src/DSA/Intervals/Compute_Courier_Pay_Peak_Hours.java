package Intervals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class Compute_Courier_Pay_Peak_Hours {

    public static double computeCourierPay(List<List<Object>> events, List<List<Double>> peakHours) {
        double basePay = 0.0d, start = 0.0d, end = 0.0d, totalPeakHourCost = 0.0d, peakHourStart = 0.0d, peakHourEnd = 0.0d, multiplier = 0.0d;
        double basePayHours = 0.0d, peakPayHours = 0.0d, rate = 0.0d, totalBasePayCost = 0.0d;
        boolean requestIsComplete = false;
        List<List<Double>> newPeakIntervalsList;
        
        for(int i = 0 ; i < events.size(); i++){
            List<Object> event = events.get(i);
            if(event.get(0).equals("ACCEPT")){
                start = ((Number) event.get(1)).doubleValue();
                basePay = ((Number) event.get(2)).doubleValue();
            } else if (event.get(0).equals("FULFILL")) {
                end = ((Number) event.get(1)).doubleValue();
                requestIsComplete = true;
//                System.out.println("start: "+start+" end: "+end);
            }

            if(requestIsComplete){
                if (peakHours.size() > 0) {
                    newPeakIntervalsList = arrangePeakHoursByMaxMultiplier(peakHours);
                    rate = (basePay / (end - start));
                    basePayHours = end - start;
                    totalBasePayCost += (rate * basePayHours * 1);

//                    System.out.println("totalBasePayCost 1: "+totalBasePayCost);

                    for(List<Double> peakHourInterval : newPeakIntervalsList) {
                        peakHourStart = (double) peakHourInterval.get(0);
                        peakHourEnd = (double) peakHourInterval.get(1);
                        multiplier = (double) peakHourInterval.get(2);

//                        System.out.println(peakHourStart + " " + peakHourEnd + " " + multiplier + " " + rate);

                        if (peakHourStart >= start && peakHourEnd <= end) {
                            peakPayHours = (peakHourEnd - peakHourStart);
                            totalPeakHourCost += (rate * peakPayHours * multiplier);
                            totalBasePayCost -= (rate * peakPayHours * 1);
                        } else if (start >= peakHourStart && start <= peakHourEnd) {
                            peakPayHours = Math.min(end, peakHourEnd) - Math.max(start, peakHourStart);
                            totalPeakHourCost += (rate * peakPayHours * multiplier);
                            totalBasePayCost -= (rate * peakPayHours * 1);
                        } else if (end >= peakHourStart && end <= peakHourEnd) {
                            peakPayHours = Math.min(end, peakHourEnd) - Math.max(start, peakHourStart);
                            totalPeakHourCost += (rate * peakPayHours * multiplier);
                            totalBasePayCost -= (rate * peakPayHours * 1);
                        }
//                        System.out.println("totalPeakHourCost: " + totalPeakHourCost);
//                        System.out.println("totalBasePayCost 2: "+totalBasePayCost);
                    }
                }else{
                    rate = (basePay / (end - start));
                    basePayHours = end - start;
                    totalPeakHourCost += (rate * basePayHours * 1);
                }
//                System.out.println("totalBasePayCost: " + totalBasePayCost);
                requestIsComplete = false;
            }
        }

        return totalPeakHourCost + totalBasePayCost;
    }

    public static List<List<Double>> arrangePeakHoursByMaxMultiplier(List<List<Double>> peakHours){

        if(arePeakHoursOverlapping(peakHours)) {
            List<Double> peakPointsList = new ArrayList<>();
            double maxMultiplier = 0, currentIntervalStart = 0.0d, currentIntervalEnd = 0.0d;

            for (List<Double> peakHour : peakHours) {
                peakPointsList.add(peakHour.get(0));
                peakPointsList.add(peakHour.get(1));
            }

            Collections.sort(peakPointsList);
            List<List<Double>> newPeakHoursList = new ArrayList<>();
            List<Double> newIntervalsList;

            for (int i = 0; i < peakPointsList.size() - 1; i++) {
                newIntervalsList = new ArrayList<>();
                newIntervalsList.add(peakPointsList.get(i));
                newIntervalsList.add(peakPointsList.get(i + 1));
                newPeakHoursList.add(newIntervalsList);
            }
//        System.out.println("newPeakHoursList: "+newPeakHoursList);

            for (List<Double> newInterval : newPeakHoursList) {
                currentIntervalStart = newInterval.get(0);
                currentIntervalEnd = newInterval.get(1);

                for (List<Double> peakHour : peakHours) {
                    if (currentIntervalStart >= peakHour.get(0) && currentIntervalEnd <= peakHour.get(1)) {
                        maxMultiplier = Math.max(maxMultiplier, peakHour.get(2));
                    }
                }
                newInterval.add(maxMultiplier);
//            System.out.println("newInterval: "+newInterval);
                maxMultiplier = 0.0d;
            }

            return newPeakHoursList;
        }
        return peakHours;
    }

    public static boolean arePeakHoursOverlapping(List<List<Double>> peakHours){

        List<Double> currentPeakHourInterval, nextPeakHourInterval;

        for(int i = 0; i < peakHours.size() - 1; i++){
            currentPeakHourInterval = peakHours.get(i);
            nextPeakHourInterval = peakHours.get(i + 1);
            if(currentPeakHourInterval.get(0) >= nextPeakHourInterval.get(0) && currentPeakHourInterval.get(0) <= nextPeakHourInterval.get(1)
                    ||
                    nextPeakHourInterval.get(0) >= currentPeakHourInterval.get(0) && nextPeakHourInterval.get(0) <= currentPeakHourInterval.get(1)
            ){
                return true;
            }
        }
        return false;
    }


    public static void main(String[] args) {
        Object[][][] eventsArray = {
                {
                        {"ACCEPT",0,20},
                        {"FULFILL",10},
                        {"ACCEPT",15,30},
                        {"FULFILL",25} // 56
                },
                {
                        {"ACCEPT",0,10},
                        {"FULFILL",10} // 30
                },
                {
                        {"ACCEPT",0,100},
                        {"FULFILL",50} // 100
                },
                {
                        {"ACCEPT",0,60},
                        {"FULFILL",30} // 140
                },
                {
                        {"ACCEPT",5,30},
                        {"FULFILL",15} // 111
                },
                {
                        {"ACCEPT",10,40},
                        {"FULFILL",30} // 40
                }

        };

        double[][][] peak_hours = {

                {
                    {5, 8, 2}
                },
                {
                    {0,10,3},
                },
                {},
                {
                        {0,10,2},
                        {5,20,3},
                        {15,30,1.5}
                },
                {
                        {0,20,2},
                        {3,12,4},
                        {8,18,3}
                },
                {
                        {0,5,2},
                        {35,40,1.5}
                }
        };

        List<List<Object>> eventsList;
        List<Object> individualEventsList;
        List<List<Double>> peakHourList;
        List<Double> individualPeakHourList;

        for(int i = 0; i < eventsArray.length; i++){
            eventsList = new ArrayList<>();
            peakHourList = new ArrayList<>();

            for(int j = 0; j < eventsArray[i].length; j++){
                individualEventsList = new ArrayList<>();
                individualEventsList.add(eventsArray[i][j][0]);
                individualEventsList.add(eventsArray[i][j][1]);

                if(eventsArray[i][j][0].equals("ACCEPT")) {
                    individualEventsList.add(eventsArray[i][j][2]);
                }
                eventsList.add(individualEventsList);
            }

            for(int k = 0 ; k < peak_hours[i].length; k++){
                individualPeakHourList = new ArrayList<>();
                individualPeakHourList.add((double) peak_hours[i][k][0]);
                individualPeakHourList.add((double) peak_hours[i][k][1]);
                individualPeakHourList.add((double) peak_hours[i][k][2]);
                peakHourList.add(individualPeakHourList);
            }

            System.out.println("Compute courier pay: "+computeCourierPay(eventsList, peakHourList));
            System.out.println("______");
        }
    }
}
