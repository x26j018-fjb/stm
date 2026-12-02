package oop;

public class App {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		final int NUMBER = 3;//登録できる学生数
		StudentManager mgr = new StudentManager(NUMBER);
		//インスタンス生成
		int cmd = -1;
		while(cmd !=0) {
			mgr.printMenu();
			cmd = Io.inI("番号を入力してください＞");
			switch(cmd) {
			case 1: mgr.list(); break; //一覧
			case 2: mgr.regist(); break; //登録
			case 3: mgr.unregist(); break; //削除
			case 4: mgr.search(); break; //検索
			default: break;
			}
			Io.msgln("");
		}
		Io.msgln("システムを終了しました");
	}

}
