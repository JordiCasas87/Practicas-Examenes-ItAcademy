package service;

import exceptions.EmptyRobotList;
import robots.EarthRobot;
import robots.Robot;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ManagerRobots {

    private Set<Robot> listRobots;

    public ManagerRobots(Set<Robot> listRobots) {
        this.listRobots = listRobots;
    }

    public void showRobots() {
        System.out.println("***Lista de tus robots: ***");
        if (listRobots.isEmpty()) {
            throw new EmptyRobotList("Esta lista esta vacia!");
        } else {
            for (Robot robot : listRobots) {
                System.out.println(robot.getTechnicalDescription());
            }
        }
    }

    public List<Robot> showSpeedEarthRobot(double velocity) {
        System.out.println("Lista de robots rapidos, mas de "+velocity+ "K/hm.");
       return listRobots.stream()
                .filter(r -> r instanceof EarthRobot)
                .filter(r -> ((EarthRobot) r).getVelocity() > velocity)
                .collect(Collectors.toList());

    }

    public List <Robot> findRobotByFabric (String constructor){
        System.out.println("Lista de robots fabricados por "+constructor+".");
        return listRobots.stream()
                .filter(r -> r.getConstructor().equalsIgnoreCase(constructor))
                .collect(Collectors.toList());
    }


}


