void main() {
    var dog = 8.0;
    var cat = 3.6;
    var paper = 763789;

    System.out.println("             ");
    System.out.println("dog = "+ dog);
    System.out.println("cat = "+ cat);
    System.out.println("paper =" + paper);

    System.out.println("             ");
    var increasingdog =  dog + 4.0;
    System.out.println("Dog increased to 4 =" + increasingdog);
    var increasingcat = cat + 4;
    System.out.println("cat increased to 4 =" + increasingcat);
    var increasingpaper = paper + 4;
    System.out.println("paper increase to 4 =" + increasingpaper);

    System.out.println("             ");
    var reducedresult1 = increasingdog - 3.5;
    System.out.println("dog reduced to 3.5 =" + reducedresult1 );
    var reducedresult2 = increasingcat - 1.6;
    System.out.println("cat reduced to 1.6 =" + reducedresult2 );
    var reducedresult3 = increasingpaper - 7639;
    System.out.println("paper reduced to 7639 =" + reducedresult2 );

    System.out.println("             ");
    var friend = 19;
    System.out.println("Friend =" + friend );
    friend = friend + 2;
    System.out.println("Friend =" + friend );
    friend = (friend / 7);
    System.out.println("Friend =" + friend );

    System.out.println("             ");
    var FirstBoxer = 78.2;
    System.out.println("First Boxer = " + FirstBoxer + "Kg");
    var SecondBoxer = 82.7;
    System.out.println("Second Boxer = " + SecondBoxer + "Kg");
    var totalweight = FirstBoxer + SecondBoxer;
    System.out.println("Total Weght = " + totalweight + "Kg");
    var weightdifference = SecondBoxer - FirstBoxer;
    System.out.println("Weight Difference between boxers = " + weightdifference + "Kg");
    var overweight= weightdifference % totalweight;
    System.out.println("Overweight = " + overweight + "Kg");
    System.out.println("                        ");
    var totalworkinghrs = 640;
    var eachwork = 8;
    var totalworkers = totalworkinghrs/eachwork;
    System.out.println("Всего работников в компании -  "   + totalworkers + " человек");
    var moreworkers = totalworkers + 94;
    float timedevidebetween = totalworkinghrs / moreworkers;
    System.out.println("Если всего в компании работает " + moreworkers + " человек ," +
            "то всего " + timedevidebetween+ " часов может быть поделено между сотрудниками");




}
