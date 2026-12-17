class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        Queue<Integer> queue = new ArrayDeque<>();
        List<List<Integer>> dependList = new ArrayList<>();
        for (int i=0;i<numCourses; i++) {
            dependList.add(new ArrayList<>());
        }
        for (int[] pair: prerequisites) {
            int course = pair[0];
            int preReq = pair[1];
            inDegree[course]++;
            dependList.get(preReq).add(course);
        }

        for (int i=0;i<inDegree.length;i++){
            if (inDegree[i] ==0) {
                queue.offer(i);
            }
        }
        int completedCourses =0;
        while (!queue.isEmpty()) {
            int indepCourse = queue.poll();
            completedCourses++;
            for (int dependency: dependList.get(indepCourse)){
                inDegree[dependency]--;
                if (inDegree[dependency] == 0){
                    queue.offer(dependency);
                }
            }
        }
        return completedCourses == numCourses;
    }
}
