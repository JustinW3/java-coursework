//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BranchingLooping {
        public static void main(String[] args){

        boolean isMilitary = false;
        boolean isSenior = false;
        boolean isTeacher = true;

                if(isMilitary && isTeacher){
                System.out.println("25% OFF");
        }
 else if(isSenior || isTeacher){
                System.out.println("15% OFF");
        }
 else if (!isTeacher) {
                System.out.println("10% OFF");
        }
 else {
                System.out.println("No discount.");
        }
        }

}
