// Akhil Palli
// Schedule checker
//10/2/2026
import java.util.ArrayList;

public class CanAttend {

	//precondition: meetings input is not a null value
	//postcondition: returns a true if none of the meeting times overlap, else it gives out a false
	public static boolean canAttend(ArrayList<MeetingInterval> meetings) {
		  for (int i = 0; i < meetings.size(); i++) {
       			 for (int j = i + 1; j < meetings.size(); j++) {

         	  MeetingInterval m1 = meetings.get(i);
            MeetingInterval m2 = meetings.get(j);

            
            if (m1.getStart() < m2.getEnd() &&
                m2.getStart() < m1.getEnd()) {

                return false; 
            }
        }
    }

    return true;
	}
	public static void main(String[] args) {
		ArrayList<MeetingInterval> meet = new ArrayList<MeetingInterval>();
		for(int i =0; i<10; i++) {
			int start = (int)(Math.random()*2399);
			int end = start + ((int)(Math.random()*(2399-start)));
			meet.add(new MeetingInterval(start, end));
		}
		System.out.println(canAttend(meet) ? "There is no conflict with attending "+meet+" meetings":"Can't attend "+meet+" meetings due to conflict");
		//please include additional testing here!
	}
}
