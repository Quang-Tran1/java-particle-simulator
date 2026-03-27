import java.awt.*;

/*
 * Description:
 * Falling Sand
 * CS 160 Fall, Section 2
 * November 23, 2025
 * Quang Tran
 */

public class SandLab
{
  public static void main(String[] args)
  {
    SandLab lab = new SandLab(120, 80);
    lab.run();
  }

  //add constants for particle types here
  public static final int EMPTY = 0;
  public static final int METAL = 1;
  public static final int SAND = 2;
  public static final int WATER = 3;
  public static final int WOOD = 4;
  public static final int VAPOR = 5;
  public static final int SMOKE = 6;
  public static final int CLOUD = 7;
  public static final int ROCK = 8;
  public static final int FIRE = 9;
  public static final int OIL = 10;
  public static final int METHANE = 11;
  public static final int ACID = 12;


  //do not add any more fields
  private int[][] grid;
  private SandDisplay display;

  public SandLab(int numRows, int numCols)
  {
    String[] names;
    names = new String[13];
    names[EMPTY] = "Empty";
    names[METAL] = "Metal";
    names[SAND] = "Sand";
    names[WATER] = "Water";
    names[WOOD] = "Wood";
    names[VAPOR] = "Vapor";
    names[SMOKE] = "Smoke";
    names[CLOUD] = "Cloud";
    names[ROCK] = "Rock";
    names[FIRE] = "Fire";
    names[OIL] = "Oil";
    names[METHANE] = "Methane";
    names[ACID] = "Acid";

    display = new SandDisplay("Falling Sand", numRows, numCols, names);
    grid = new int[numRows][numCols];
  }

  //called when the user clicks on a location using the given tool
  private void locationClicked(int row, int col, int tool)
  {
      grid[row][col] = tool;
  }

  //copies each element of grid into the display
  public void updateDisplay()
  {
      for (int row = 0; row < grid.length; row++){
          for (int col = 0; col < grid[row].length; col++){

              switch (grid[row][col]){
                  case EMPTY:
                      display.setColor(row, col,  new Color(0,0,0));
                      break;
                  case METAL:
                      display.setColor(row, col, new Color(145, 145, 145));
                      break;
                  case SAND:
                      display.setColor(row, col, new Color(237, 228, 178));
                      break;
                  case WATER:
                      display.setColor(row, col, new Color(43, 177, 255));
                      break;
                  case WOOD:
                      display.setColor(row, col, new Color(120, 93, 20));
                      break;
                  case VAPOR:
                      display.setColor(row, col, new Color(153, 186, 222));
                      break;
                  case SMOKE:
                      display.setColor(row, col, new Color(102, 102, 102));
                      break;
                  case CLOUD:
                      display.setColor(row, col, new Color(163, 163, 163));
                      break;
                  case ROCK:
                      display.setColor(row, col, new Color(94, 87, 75));
                      break;
                  case FIRE:
                      display.setColor(row, col, new Color(255, 103, 61));
                      break;
                  case OIL:
                      display.setColor(row, col, new Color(240, 218, 185));
                      break;
                  case METHANE:
                      display.setColor(row, col, new Color(242, 242, 223));
                      break;
                  case ACID:
                      display.setColor(row, col, new Color(75, 227, 110));
                      break;
              }

          }
      }
  }

  //called repeatedly.
  //causes one random particle to maybe do something.
  public void step()
  {
      int randRow = (int)(Math.random()*grid.length);
      int randCol = (int)(Math.random()*grid[0].length);

      final int rowAbove = randRow-1;
      final int rowBelow = randRow+1;
      final int colRight = randCol+1;
      final int colLeft = randCol-1;

      int aboveElement = rowAbove >= 0             ? grid[rowAbove][randCol]: -1;
      int belowElement = rowBelow < grid.length    ? grid[rowBelow][randCol]: -1;
      int rightElement = colRight < grid[0].length ? grid[randRow][colRight]: -1;
      int leftElement = colLeft >= 0               ? grid[randRow][colLeft]: -1;

      boolean belowIsEmpty = belowElement == EMPTY;
      boolean aboveIsEmpty = aboveElement == EMPTY;
      boolean belowIsGas = belowElement == VAPOR || belowElement == SMOKE || belowElement == CLOUD || belowElement == METHANE;
      boolean aboveIsSolid = aboveElement == METAL || aboveElement == SAND || aboveElement == WOOD || aboveElement == ROCK;
      boolean belowIsLiquid = belowElement == WATER || belowElement == OIL || belowElement == ACID;
      boolean aboveIsLiquid = aboveElement == WATER || aboveElement == OIL || aboveElement == ACID;

      double randNum = Math.random();
      double randNum2 = Math.random();

      switch (grid[randRow][randCol]){
          case SAND:
              if (belowIsEmpty || belowIsGas || belowIsLiquid) {
                  int temp = grid[rowBelow][randCol];
                  grid[rowBelow][randCol] = SAND;
                  grid[randRow][randCol] = temp;
              } else if (randNum < 0.02 && (rightElement == EMPTY || rightElement == WATER)){
                  int temp = grid[randRow][colRight];
                  grid[randRow][colRight] = SAND;
                  grid[randRow][randCol] = temp;
              } else if (randNum < 0.04 && (leftElement == EMPTY || leftElement == WATER)){
                  int temp = grid[randRow][colLeft];
                  grid[randRow][colLeft] = SAND;
                  grid[randRow][randCol] = temp;
              }
              break;
          case WATER:
              if (belowIsEmpty || belowIsGas || belowElement == OIL){
                  int temp = grid[rowBelow][randCol];
                  grid[rowBelow][randCol] = WATER;
                  grid[randRow][randCol] = temp;
              } else if (randNum >= 0.5 && rightElement == EMPTY){
                  grid[randRow][colRight] = WATER;
                  grid[randRow][randCol] = EMPTY;
              } else if (randNum < 0.5 && leftElement == EMPTY){
                  grid[randRow][colLeft] = WATER;
                  grid[randRow][randCol] = EMPTY;
              }

              if (randNum < 0.00005){
                  grid[randRow][randCol] = VAPOR;
              }
              break;
          case WOOD:
              if (belowIsEmpty || belowIsGas) {
                  grid[rowBelow][randCol] = WOOD;
                  grid[randRow][randCol] = EMPTY;
              } else if (aboveElement == WATER || aboveElement == OIL) {
                  int temp = grid[rowAbove][randCol];
                  grid[rowAbove][randCol] = WOOD;
                  grid[randRow][randCol] = temp;
              }
              if (randNum < 0.02) {
                  if (belowElement == WATER) {
                      grid[rowBelow][randCol] = WOOD;
                  } else if (aboveElement == WATER) {
                      grid[rowAbove][randCol] = WOOD;
                  } else if (rightElement == WATER) {
                      grid[randRow][colRight] = WOOD;
                  } else if (leftElement == WATER) {
                      grid[randRow][colLeft] = WOOD;
                  }
              }
              break;
          case VAPOR:
              if (aboveIsEmpty || aboveIsLiquid || aboveElement == SMOKE || aboveElement == CLOUD){
                  int temp = grid[rowAbove][randCol];
                  grid[rowAbove][randCol] = VAPOR;
                  grid[randRow][randCol] = temp;
              } else if (randNum >= 0.5 && rightElement == EMPTY){
                  grid[randRow][colRight] = VAPOR;
                  grid[randRow][randCol] = EMPTY;
              } else if (randNum < 0.5 && leftElement == EMPTY){
                  grid[randRow][colLeft] = VAPOR;
                  grid[randRow][randCol] = EMPTY;
              }

              if (randNum < 0.005 && belowElement == VAPOR && aboveElement == VAPOR && leftElement == VAPOR && rightElement == VAPOR){
                  grid[randRow][randCol] = CLOUD;
                  grid[rowBelow][randCol] = EMPTY;
                  grid[rowAbove][randCol] = EMPTY;
                  grid[randRow][colLeft] = EMPTY;
                  grid[randRow][colRight] = EMPTY;

              }
              break;
          case SMOKE:
              if (aboveIsEmpty || aboveIsLiquid || aboveElement == CLOUD){
                  int temp = grid[rowAbove][randCol];
                  grid[rowAbove][randCol] = SMOKE;
                  grid[randRow][randCol] = temp;
              } else if (randNum >= 0.5 && rightElement == EMPTY){
                  grid[randRow][colRight] = SMOKE;
                  grid[randRow][randCol] = EMPTY;
              } else if (randNum < 0.5 && leftElement == EMPTY){
                  grid[randRow][colLeft] = SMOKE;
                  grid[randRow][randCol] = EMPTY;
              }

              if (randNum < 0.0005){
                  grid[randRow][randCol] = EMPTY;
              }
              break;
          case CLOUD:
              if (randRow > 40 || aboveIsLiquid){
                  int temp = grid[rowAbove][randCol];
                  grid[rowAbove][randCol] = CLOUD;
                  grid[randRow][randCol] = temp;
              } else if (randRow < 20 || belowElement == VAPOR || belowElement == SMOKE) {
                  int temp = grid[rowBelow][randCol];
                  grid[rowBelow][randCol] = CLOUD;
                  grid[randRow][randCol] = temp;
              } else if (randNum >= 0.5 && rightElement == EMPTY){
                  grid[randRow][colRight] = CLOUD;
                  grid[randRow][randCol] = EMPTY;
              } else if (randNum < 0.5 && leftElement == EMPTY){
                  grid[randRow][colLeft] = CLOUD;
                  grid[randRow][randCol] = EMPTY;
              }

              if (randNum < 0.96){
                  return;
              } else if (randNum < 0.98 && belowElement == EMPTY){
                  grid[rowBelow][randCol] = WATER;
              } else {
                  grid[randRow][randCol] = EMPTY;
              }
              break;
          case ROCK:
              if (belowIsEmpty || belowIsGas || belowIsLiquid || belowElement == SAND || belowElement == WOOD) {
                  int temp = grid[rowBelow][randCol];
                  grid[rowBelow][randCol] = ROCK;
                  grid[randRow][randCol] = temp;
              } else if (randNum < 0.01 && (rightElement == EMPTY || rightElement == WATER || rightElement == SAND || rightElement == WOOD)){
                  int temp = grid[randRow][colRight];
                  grid[randRow][colRight] = ROCK;
                  grid[randRow][randCol] = temp;
              } else if (randNum < 0.02 && (leftElement == EMPTY || leftElement == WATER || leftElement == SAND || leftElement == WOOD)){
                  int temp = grid[randRow][colLeft];
                  grid[randRow][colLeft] = ROCK;
                  grid[randRow][randCol] = temp;
              }
              break;
          case FIRE:
              if (belowElement == OIL || aboveElement == OIL || leftElement == OIL || rightElement == OIL){
                  if (randNum2 < 0.965){
                      if (aboveElement == EMPTY) {
                          grid[rowAbove][randCol] = FIRE;
                      }
                  } else if (randNum2 < 0.99){
                      if (belowElement == OIL) {
                          grid[rowBelow][randCol] = FIRE;
                      } else if (aboveElement == OIL) {
                          grid[rowAbove][randCol] = FIRE;
                      } else if (rightElement == OIL) {
                          grid[randRow][colRight] = FIRE;
                      } else if (leftElement == OIL) {
                          grid[randRow][colLeft] = FIRE;
                      }
                  }
              }
              if (randNum < 0.08 || belowElement == METHANE || aboveElement == METHANE || leftElement == METHANE || rightElement == METHANE) {
                  if (belowElement == WOOD || belowElement == METHANE) {
                      grid[rowBelow][randCol] = FIRE;
                  } else if (aboveElement == WOOD || aboveElement == METHANE) {
                      grid[rowAbove][randCol] = FIRE;
                  } else if (rightElement == WOOD || rightElement == METHANE) {
                      grid[randRow][colRight] = FIRE;
                  } else if (leftElement == WOOD || leftElement == METHANE) {
                      grid[randRow][colLeft] = FIRE;
                  }
              } else if (randNum < 0.10 || belowElement == WATER || aboveElement == WATER || leftElement == WATER || rightElement == WATER) {
                  grid[randRow][randCol] = EMPTY;
                  if (aboveElement == EMPTY)
                      grid[rowAbove][randCol] = SMOKE;
              } else {
                  return;
              }
              break;
          case OIL:
              if (belowIsEmpty || belowIsGas) {
                  int temp = grid[rowBelow][randCol];
                  grid[rowBelow][randCol] = OIL;
                  grid[randRow][randCol] = temp;
              } else if (randNum < 0.2 && (rightElement == EMPTY || rightElement == WATER)){
                  int temp = grid[randRow][colRight];
                  grid[randRow][colRight] = OIL;
                  grid[randRow][randCol] = temp;
              } else if (randNum < 0.4 && (leftElement == EMPTY || leftElement == WATER)){
                  int temp = grid[randRow][colLeft];
                  grid[randRow][colLeft] = OIL;
                  grid[randRow][randCol] = temp;
              }
              break;
          case METHANE:
              if (aboveIsEmpty || aboveIsLiquid){
                  int temp = grid[rowAbove][randCol];
                  grid[rowAbove][randCol] = METHANE;
                  grid[randRow][randCol] = temp;
              } else if (randNum >= 0.5 && rightElement == EMPTY){
                  grid[randRow][colRight] = METHANE;
                  grid[randRow][randCol] = EMPTY;
              } else if (randNum < 0.5 && leftElement == EMPTY){
                  grid[randRow][colLeft] = METHANE;
                  grid[randRow][randCol] = EMPTY;
              }
              break;
          case ACID:
              if (belowIsEmpty || belowIsGas || belowElement == OIL){
                  int temp = grid[rowBelow][randCol];
                  grid[rowBelow][randCol] = ACID;
                  grid[randRow][randCol] = temp;
              } else if (belowElement == WATER || aboveElement == WATER || leftElement == WATER || rightElement == WATER) {
                  if (belowElement == WATER) {
                      grid[randRow][randCol] = EMPTY;
                      grid[rowBelow][randCol] = VAPOR;
                  } else if (aboveElement == WATER) {
                      grid[randRow][randCol] = EMPTY;
                      grid[rowAbove][randCol] = VAPOR;
                  } else if (rightElement == WATER) {
                      grid[randRow][randCol] = EMPTY;
                      grid[randRow][colRight] = VAPOR;
                  } else {
                      grid[randRow][randCol] = EMPTY;
                      grid[randRow][colLeft] = VAPOR;
                  }
              }else if (randNum >= 0.5 && rightElement == EMPTY){
                  grid[randRow][colRight] = ACID;
                  grid[randRow][randCol] = EMPTY;
              } else if (randNum < 0.5 && leftElement == EMPTY){
                  grid[randRow][colLeft] = ACID;
                  grid[randRow][randCol] = EMPTY;
              }

              if (randNum2 < 0.001){
                  if (belowElement == METAL || belowElement == SAND || belowElement == ROCK || belowElement == WOOD) {
                      grid[rowBelow][randCol] = EMPTY;
                  } else if (aboveElement == METAL || aboveElement == SAND || aboveElement == ROCK || aboveElement == WOOD) {
                      grid[rowAbove][randCol] = EMPTY;
                  } else if (rightElement == METAL || rightElement == SAND || rightElement == ROCK || rightElement == WOOD) {
                      grid[randRow][colRight] = EMPTY;
                  } else if (leftElement == METAL || leftElement == SAND || leftElement == ROCK || rightElement == WOOD) {
                      grid[randRow][colLeft] = EMPTY;
                  }
              }
              break;
      }

  }

  //do not modify
  public void run()
  {
    while (true)
    {
      for (int i = 0; i < display.getSpeed(); i++)
        step();
      updateDisplay();
      display.repaint();
      display.pause(1);  //wait for redrawing and for mouse
      int[] mouseLoc = display.getMouseLocation();
      if (mouseLoc != null)  //test if mouse clicked
        locationClicked(mouseLoc[0], mouseLoc[1], display.getTool());
    }
  }
}
