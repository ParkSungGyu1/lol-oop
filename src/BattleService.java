class BattleService {

	public boolean attack(Character character) {
        try {
            character.attackInternal();
            return true;// 성공
        }catch (IllegalStateException e) {
            // 외부에서는 예외를 삼키고
            // 안정적인 결과로 변환
            return false;
        }
    }

}