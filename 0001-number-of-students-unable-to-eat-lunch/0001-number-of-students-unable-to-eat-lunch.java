class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> st = new LinkedList<>();
        for(int student : students) st.add(student);
        Stack<Integer> sa = new Stack<>();
        for(int i=sandwiches.length-1;i>=0;i--) sa.push(sandwiches[i]);
        int rotations = 0;
        while(!st.isEmpty()&&!sa.isEmpty()){
            if(st.peek()==sa.peek()){
                st.remove();
                sa.pop();
                rotations=0;
            }
            else{
                st.add(st.remove());
                rotations++;
            }
            if(rotations == st.size()) return rotations;
        }
        return 0;
    }
}