// create data visualisation of my cats meows and the context surroudning them
// perhaps visualise as simplified cat sketches or have the data draw out her
// or represent in circles/ shapes of different colour and size
// wake up = #FDFFB2 yellow
// demand = #E9B2FF pruple
// hungry = #FFDCB2 orange
// greeting = #B2FFB7 green
// angry = #FF4B4B red
// company = #FFB4FE pink
// talking back = #90FAFF light blue
// loud = big iris
// normal = med iris
// quiet = small iris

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


void setup() {
  size(1000, 1000);

  color wake;
  wake = #FDFFB2;

  color greeting;
  greeting = #B2FFB7;

  color demand;
  demand = #E9B2FF;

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


  cat1 = new Cat(0, 0, l, color(wake));

  cat2 = new Cat(70, 0, s, color(greeting));

  cat3 = new Cat(140, 0, m, color(demand));

  cat4 = new Cat(210, 0, m, color(greeting));
}


void draw() {
  background(150);

  cat1.display();
  cat2.display();
  cat3.display();
  cat4.display();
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
