

    public class Game{

        int secret_num;

        Game(int secret_num){

            this.secret_num = secret_num;

        }
    


        States returnValue(int z){

            int distance = z - secret_num;
            distance = Math.abs(distance);
                        
            switch(distance){

                case 0:return States.Correct;
                case 1:return States.Very_Close;
                case 2:return States.Close;
                case 3,4,5:return States.Far;
                default:return States.Far;

            }




        }


    }