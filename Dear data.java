// create data visualisation of my cats meows and the context surroudning them
// perhaps visualise as simplified cat sketches or have the data draw out her
// or represent in circles/ shapes of different colour and size
// wake up = #FDFFB2 yellow
// demand = #AD6FFF pruple
// hungry = #FFDCB2 orange
// greeting = #B2FFB7 green
// angry = #FF4B4B red
// company = #FFB4FE pink
// talking back = #90FAFF light blue
// loud = big iris
// normal = med iris
// quiet = small iris


PImage img;

boolean l = false;
boolean u = false;
boolean n = false;
boolean a = false;
    


Cat cat1;
Cat cat2;
Cat cat3;
Cat cat4;
Cat cat5;
Cat cat6;
Cat cat7;
Cat cat8;
Cat cat9;
Cat cat10;
Cat cat11;
Cat cat12;
Cat cat13;
Cat cat14;
Cat cat15;
Cat cat16;
Cat cat17;
Cat cat18;
Cat cat19;
Cat cat20;
Cat cat21;
Cat cat22;
Cat cat23;
Cat cat24;
Cat cat25;
Cat cat26;
Cat cat27;
Cat cat28;
Cat cat29;
Cat cat30;
Cat cat31;
Cat cat32;
Cat cat33;
Cat cat34;
Cat cat35;
Cat cat36;
Cat cat37;
Cat cat38;
Cat cat39;
Cat cat40;
Cat cat41;
Cat cat42;
Cat cat43;
Cat cat44;
Cat cat45;
Cat cat46;
Cat cat47;
Cat cat48;
Cat cat49;
Cat cat50;
Cat cat51;
Cat cat52;
Cat cat53;
Cat cat54;
Cat cat55;
Cat cat56;
Cat cat57;
Cat cat58;
Cat cat59;
Cat cat60;
Cat cat61;
Cat cat62;
Cat cat63;
Cat cat64;
Cat cat65;
Cat cat66;
Cat cat67;
Cat cat68;
Cat cat69;
Cat cat70;
Cat cat71;
Cat cat72;
Cat cat73;
Cat cat74;
Cat cat75;
Cat cat76;
Cat cat77;
Cat cat78;
Cat cat79;
Cat cat80;
Cat cat81;
Cat cat82;
Cat cat83;
Cat cat84;
Cat cat85;
Cat cat86;
Cat cat87;
Cat cat88;
Cat cat89;
Cat cat90;
Cat cat91;
Cat cat92;
Cat cat93;
Cat cat94;
Cat cat95;
Cat cat96;
Cat cat97;
Cat cat98;
Cat cat99;
Cat cat100;
Cat cat101;
Cat cat102;
Cat cat103;
Cat cat104;
Cat cat105;
Cat cat106;
Cat cat107;
Cat cat108;
Cat cat109;
Cat cat110;
Cat cat111;
Cat cat112;


void setup() {
  size(990, 600);
 
  img = loadImage("luna1.jpg");

  color wake;
  wake = #FDFFB2;

  color greeting;
  greeting = #B2FFB7;

  color demand;
  demand = #AD6FFF;

  color hungry;
  hungry =  #FFDCB2;

  color angry;
  angry = #FF4B4B;

  color company;
  company = #FFB4FE;

  color talk;
  talk = #90FAFF;

  float s;
  s = 6;

  float m;
  m=9;

  float l;
  l=12;


  cat1 = new Cat(0, 0, l, color(demand));

  cat2 = new Cat(70, 0, s, color(greeting));

  cat3 = new Cat(140, 0, m, color(demand));

  cat4 = new Cat(210, 0, m, color(greeting));

  cat5 = new Cat(280, 0, s, color(wake));
  
  cat6 = new Cat(350, 0, s, color(wake));
  
  cat7 = new Cat(420, 0, l, color(demand));
  
  cat8 = new Cat(490, 0, s, color(demand));
  
  cat9 = new Cat(560, 0, l, color(talk));
  
  cat10 = new Cat(630, 0, m, color(greeting));
  
  cat11 = new Cat(700, 0, l, color(demand));
  
  cat12 = new Cat(770, 0, l, color(hungry));
  
  cat13 = new Cat(840, 0, s, color(company));
  
  cat14 = new Cat(910, 0, s, color(angry));
  
  cat15 = new Cat(0, 70, l, color(company));
  
  cat16 = new Cat(70, 70, l, color(talk));
  
  cat17 = new Cat(140, 70, s, color(greeting));
  
  cat18 = new Cat(210, 70, l, color(company));
  
  cat19 = new Cat(280, 70, m, color(demand));
  
  cat20 = new Cat(350, 70, m, color(talk));
  
  cat21 = new Cat(420, 70, l, color(company));
  
  cat22= new Cat(490, 70, m, color(company));
  
  cat23 = new Cat(560, 70, l, color(company));
  
  cat24 = new Cat(630, 70, l, color(demand));
  
  cat25 = new Cat(700, 70, m, color(talk));
  
  cat26 = new Cat(770, 70, m, color(hungry));
  
  cat27 = new Cat(840, 70, l, color(hungry));
  
  cat28 = new Cat(910, 70, m, color(company));
  
  cat29 = new Cat(0, 140, s, color(hungry));
  
  cat30 = new Cat(70, 140, m, color(company));
  
  cat31 = new Cat(140, 140, m, color(hungry));
  
  cat32 = new Cat(210, 140, m, color(hungry));
  
  cat33 = new Cat(280, 140, m, color(talk));
  
  cat34 = new Cat(350, 140, m, color(talk));
  
  cat35 = new Cat(420, 140, m, color(demand));
  
  cat36 = new Cat(490, 140, s, color(company));
  
  cat37 = new Cat(560, 140, l, color(hungry));
  
  cat38 = new Cat(630, 140, l, color(demand));
  
  cat39 = new Cat(700, 140, m, color(company));
  
  cat40 = new Cat(770, 140, m, color(hungry));

  cat41 = new Cat(840, 140, m, color(hungry));
  
  cat42 = new Cat(910, 140, l, color(company));
  
  cat43 = new Cat(0, 210, m, color(demand));
  
  cat44 = new Cat(70, 210, l, color(angry));
  
  cat45 = new Cat(140, 210, m, color(demand));
  
  cat46 = new Cat(210, 210, l, color(hungry));
  
  cat47 = new Cat(280, 210, l, color(hungry));
  
  cat48 = new Cat(350, 210, m, color(talk));
  
  cat49 = new Cat(420, 210, m, color(company));
  
  cat50 = new Cat(490, 210, m, color(talk));
  
  cat51 = new Cat(560, 210, s, color(demand));
  
  cat52 = new Cat(630, 210, m, color(angry));
  
  cat53 = new Cat(700, 210, m, color(company));
  
  cat54 = new Cat(770, 210, m, color(greeting));
  
  cat55 = new Cat(840, 210, l, color(company));
  
  cat56 = new Cat(910, 210, l, color(talk));
  
  cat57 = new Cat(0, 280, m, color(company));
  
  cat58 = new Cat(70, 280, m, color(demand));
  
  cat59 = new Cat(140, 280, m, color(talk));
  
  cat60 = new Cat(210, 280, l, color(hungry));
  
  cat61 = new Cat(280, 280, m, color(angry));
  
  cat62 = new Cat(350, 280, l, color(hungry));
  
  cat63 = new Cat(420, 280, m, color(angry));
  
  cat64 = new Cat(490, 280, m, color(hungry));
  
  cat65 = new Cat(560, 280, l, color(hungry));
  
  cat66 = new Cat(630, 280, m, color(hungry));
  
  cat67 = new Cat(700, 280, l, color(hungry));
  
  cat68 = new Cat(770, 280, m, color(hungry));
  
  cat69 = new Cat(840, 280, l, color(talk));

  cat70 = new Cat(910, 280, l, color(talk));
  
  cat71 = new Cat(0, 350, m, color(hungry));
  
  cat72 = new Cat(70, 350, l, color(talk));
  
  cat73 = new Cat(140, 350, s, color(talk));
  
  cat74 = new Cat(210, 350, l, color(demand));
  
  cat75 = new Cat(280, 350, m, color(talk));
  
  cat76 = new Cat(350, 350, m, color(demand));
  
  cat77 = new Cat(420, 350, l, color(hungry));
  
  cat78 = new Cat(490, 350, m, color(hungry));
  
  cat79 = new Cat(560, 350, m, color(hungry));
  
  cat80 = new Cat(630, 350, m, color(talk));
  
  cat81 = new Cat(700, 350, l, color(hungry));
  
  cat82 = new Cat(770, 350, m, color(hungry));
  
  cat83 = new Cat(840, 350, l, color(hungry));
  
  cat84 = new Cat(910, 350, l, color(demand));
  
  cat85 = new Cat(0, 420, l, color(talk));
  
  cat86 = new Cat(70, 420, s, color(talk));
  
  cat87 = new Cat(140, 420, l, color(talk));
  
  cat88 = new Cat(210, 420, m, color(demand));
  
  cat89 = new Cat(280, 420, l, color(company));
  
  cat90 = new Cat(350, 420, l, color(demand));
  
  cat91 = new Cat(420, 420, m, color(hungry));
  
  cat92 = new Cat(490, 420, m, color(hungry));
  
  cat93 = new Cat(560, 420, l, color(talk));
  
  cat94 = new Cat(630, 420, l, color(company));
  
  cat95 = new Cat(700, 420, m, color(demand));
  
  cat96 = new Cat(770, 420, l, color(talk));
  
  cat97 = new Cat(840, 420, m, color(greeting));
  
  cat98 = new Cat(910, 420, s, color(company));
  
  cat99 = new Cat(0, 490, m, color(talk));
  
  cat100 = new Cat(70, 490, l, color(hungry));
  
  cat101 = new Cat(140, 490, m, color(greeting));
  
    cat102 = new Cat(210, 490, s, color(wake));
    
  cat103 = new Cat(280, 490, m, color(company));
  
  cat104 = new Cat(350, 490, l, color(angry));
  
  cat105 = new Cat(420, 490, m, color(hungry));
  
    cat106 = new Cat(490, 490, s, color(wake));
    
  cat107 = new Cat(560, 490, m, color(hungry));
  
  cat108 = new Cat(630, 490, l, color(demand));
  
  cat109 = new Cat(700, 490, m, color(demand));
  
  cat110 = new Cat(770, 490, s, color(talk));
  
  cat111 = new Cat(840, 490, l, color(hungry));
  
  cat112 = new Cat(910, 490, m, color(demand));





}


void draw() {
  background(150);
 
  cat1.display();
  cat2.display();
  cat3.display();
  cat4.display();
  cat5.display();
  cat6.display();
  cat7.display();
  cat8.display();
  cat9.display();
 cat10.display();
  cat11.display();
cat12.display();
cat13.display();
cat14.display();
cat15.display();
cat16.display();
cat17.display();
cat18.display();
cat19.display();
cat20.display();
cat21.display();
cat22.display();
cat23.display();
cat24.display();
cat25.display();
cat26.display();
cat27.display();
cat28.display();
cat29.display();
cat30.display();
cat31.display();
cat32.display();
cat33.display();
cat34.display();
cat35.display();
cat36.display();
cat37.display();
cat38.display();
cat39.display();
cat40.display();
cat41.display();
cat42.display();
cat43.display();
cat44.display();
cat45.display();
cat46.display();
cat47.display();
cat48.display();
cat49.display();
cat50.display();
cat51.display();
cat52.display();
cat53.display();
cat54.display();
cat55.display();
cat56.display();
cat57.display();
cat58.display();
cat59.display();
cat60.display();
cat61.display();
cat62.display();
cat63.display();
cat64.display();
cat65.display();
cat66.display();
cat67.display();
cat68.display();
cat69.display();
cat70.display();
cat71.display();
cat72.display();
cat73.display();
cat74.display();
cat75.display();
cat76.display();
cat77.display();
cat78.display();
cat79.display();
cat80.display();
cat81.display();
cat82.display();
cat83.display();
cat84.display();
cat85.display();
cat86.display();
cat87.display();
cat88.display();
cat89.display();
cat90.display();
cat91.display();
cat92.display();
cat93.display();
cat94.display();
cat95.display();
cat96.display();
cat97.display();
cat98.display();
cat99.display();
cat100.display();
cat101.display();
cat102.display();
cat103.display();
cat104.display();
cat105.display();
cat106.display();
cat107.display();
cat108.display();
cat109.display();
cat110.display();
cat111.display();
cat112.display();


if (l && u && n && a) {
    image(img, 0, 0, width, height);
  
}
}

class Cat {

  float x;
  float y;

  float irisSize;
  color eyeColour;


  Cat(float xPos, float yPos, float iris, color eye) {

    x = xPos;
    y = yPos;

    irisSize = iris;
    eyeColour = eye;
  }


  void display() {

    pushMatrix();

    translate(x, y);

    fill(158, 105, 55);
    beginShape();
    vertex(14, 46);
    vertex(26, 20);
    vertex(36, 35);
    endShape(CLOSE);

    fill(158, 105, 55);
    beginShape();
    line(66, 46, 54, 20);
    line(54, 20, 44, 35);
    vertex(66, 46);
    vertex(54, 20);
    vertex(44, 35);
    endShape(CLOSE);

    fill(158, 105, 55);
    ellipse(40, 60, 60, 50);

    fill(#FFFFFF);
    ellipse(25, 55, 17, 13);
    ellipse(55, 55, 17, 13);

    fill(eyeColour);
    circle(25, 55, irisSize);
    circle(55, 55, irisSize);

    fill(#FF5D7D);
    triangle(35, 65, 45, 65, 40, 70);

    popMatrix();
  }
}
  
 

 void keyPressed() {
  if (key == 'l') l = true;
  if (key == 'u') u = true;
  if (key == 'n') n = true;
  if (key == 'a') a = true;
}

void keyReleased() {
  if (key == 'l') l = false;
  if (key == 'u') u = false;
  if (key == 'n') n = false;
  if (key == 'a') a = false;
}