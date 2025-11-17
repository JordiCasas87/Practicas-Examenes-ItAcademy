import interficie.ResistanceEvaluable;
import model.TypeTractionEarth;
import model.TypeTractionWater;
import robots.EarthRobot;
import robots.Robot;
import robots.WaterRobot;
import robots.WindRobot;
import service.ManagerRobots;
import service.ResistanceReportPrinter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainApp {
    public static void main(String[] args) {



        EarthRobot robot1 = new EarthRobot("RompeRocas","fabricaTOPO", LocalDate.of(2024,11,12),LocalDate.of(2024,12,12),120, TypeTractionEarth.ORUGA);
        WaterRobot robot2 = new WaterRobot("Ballenato","ALgaDeMar Constuctions", LocalDate.of(2024,11,12),LocalDate.of(2024,12,12),300, TypeTractionWater.HELICE);
        WindRobot robot3 = new WindRobot("Aguila Vieja","La helice fabric",  LocalDate.of(2024,11,12),LocalDate.of(2024,12,12),1500,4);
        EarthRobot robot4 = new EarthRobot("RocasXXX","fabricaTOPO", LocalDate.of(2024,11,12),LocalDate.of(2024,12,12),200, TypeTractionEarth.RUEDAS);
        WindRobot robot5= new WindRobot("PALOMA","La MECHA ",  LocalDate.of(2024,11,12),LocalDate.of(2024,12,12),1500,90);
        EarthRobot robot6 = new EarthRobot("PEDRUSCO","fabricaTOPO", LocalDate.of(2024,11,12),LocalDate.of(2024,12,12),120, TypeTractionEarth.ORUGA);

        HashSet <Robot> listRobot = new HashSet<>(Set.of(robot1,robot2,robot3,robot4));
        HashSet <Robot> listRobot2 = new HashSet<> ();
        ArrayList <ResistanceEvaluable> listRobot3 = new ArrayList<ResistanceEvaluable> ();
        listRobot3.add(robot4);
        listRobot3.add(robot5);
        listRobot3.add(robot6);
        //listRobot3.add(robot2);
        listRobot3.add(robot1);
        listRobot3.add(robot3);

        ManagerRobots manager1 = new ManagerRobots(listRobot);
        ManagerRobots manager2 = new ManagerRobots(listRobot2);


        manager1.showRobots();
        System.out.println();

        List<Robot> speedRobot = manager1.showSpeedEarthRobot(120);
        speedRobot.forEach(r-> System.out.println(r.getTechnicalDescription()));
        System.out.println();

        List <Robot> listConstructor = manager1.findRobotByFabric("fabricatopo");
        listConstructor.forEach(c -> System.out.println(c.getTechnicalDescription()));
        System.out.println();

       // manager2.showRobots();
        System.out.println();

        ResistanceReportPrinter report11 = new ResistanceReportPrinter();

        report11.printReport(listRobot3);


        //System.out.println(robot1.getTechnicalDescription());
        //System.out.println(robot2.getTechnicalDescription());
        //System.out.println(robot3.getTechnicalDescription());


    }
}
