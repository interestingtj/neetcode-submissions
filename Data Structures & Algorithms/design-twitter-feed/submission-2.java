class Twitter {
    Map<Integer,List<Integer>> userTweet;
    Map<Integer,Integer> tweetTime;
    Map<Integer,List<Integer>> followMap;
    int count;
    public Twitter() {
        userTweet=new HashMap<>();
        tweetTime=new HashMap<>();
        followMap=new HashMap<>();
        count=1;
    }
    
    public void postTweet(int userId, int tweetId) {
        if(!userTweet.containsKey(userId)){
            userTweet.put(userId,new ArrayList<>());
        }
        if(!followMap.containsKey(userId)){
            followMap.put(userId,new ArrayList<>());
            followMap.get(userId).add(userId);
        }
        userTweet.get(userId).add(tweetId);
        tweetTime.put(tweetId,count);
        count++;
    }
    
    public List<Integer> getNewsFeed(int userId) {
        int[] tweets=new int[count];
        for(int followId:followMap.get(userId)){
            if(!userTweet.containsKey(followId)){
                continue;
            }
            for(int tweetId:userTweet.get(followId)){
                tweets[tweetTime.get(tweetId)]=tweetId;
            }
        }
        List<Integer> res=new ArrayList<>();
        int res_count=0;
        for(int i=count-1;i>=0;i--){
            if(tweets[i]!=0){
                res.add(tweets[i]);
                res_count++;
            }
            if(res_count==10){
                return res;
            }
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        if(!followMap.containsKey(followerId)){
            followMap.put(followerId,new ArrayList<>());
            followMap.get(followerId).add(followerId);
        }
        followMap.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followerId==followeeId){
            return;
        }
        List<Integer> list=followMap.get(followerId);
        for(int i=0;i<list.size();i++){
            if(list.get(i).equals(followeeId)){
                list.remove(i);
                i--;
            }
        }

    }
}
