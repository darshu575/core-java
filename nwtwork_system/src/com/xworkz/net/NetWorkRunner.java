package com.xworkz.net;

import com.xworkz.airtle.Airtle;
import com.xworkz.jio.JioNetwork;
import com.xworkz.vi.ViNetwork;

import java.sql.SQLOutput;

public class NetWorkRunner {
    public static void main(String arg[]){
        System.out.println("the Airle details");
        Airtle airtle=new Airtle();
        airtle.airtleId=1;
        airtle.airtleArea="vijayanaga";
        airtle.airtleRange=10;
        System.out.println("the id is:"+airtle.airtleId);
        System.out.println("the area is:"+airtle.airtleArea);
        System.out.println("the range is:"+airtle.airtleRange);
        System.out.println("the vi details");
        ViNetwork viNetwork=new ViNetwork();
        viNetwork.viId=2;
       viNetwork.viArea="Rajajinagar";
       viNetwork.viRange=15;
        System.out.println("the id is:"+viNetwork.viId);
        System.out.println("the area is:"+viNetwork.viArea);
        System.out.println("the range is:"+viNetwork.viRange);
        System.out.println("the jio details");
        JioNetwork jioNetwork=new JioNetwork();
        jioNetwork.jioId=3;
        jioNetwork.jioArea="hebbal";
        jioNetwork.jioRange=20;
        System.out.println("the id is"+jioNetwork.jioId);
        System.out.println("the area is:"+jioNetwork.jioArea);
        System.out.println("the range is:"+jioNetwork.jioRange);


    }
}
