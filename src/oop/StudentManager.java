package oop;

public class StudentManager {
	private Student[] student = null;//学生インスタンスを保存する配列
	private int count = 0;//学生インスタンスの登録数
	public final String[] MENU_ITEMS = {"終了","一覧","登録","削除","検索"};

	StudentManager(int size){//コンストラクタ
		this.student =new Student[size];//指定された値を要素数にして配列を作る
	}

	//privateメソッド
	//機能タイトルの強調表示
	private void title(String title) {
		String deco = "#".repeat(10);//タイトルの前後につける装飾
		title = "["+title+"]";//タイトル文字を[]で囲む
		Io.msgln(deco+title+deco);//Ioクラスを使って表示
	}

	//登録数0チェック。0だとtrue、それ以外ならfalseが戻る
	private boolean isZero() {
		if(this.count < 1 ) {//1未満なら登録されていない
			Io.msgln("学生情報が登録されていません");
			return true;
		}
		return false;//登録数が0じゃなければfalseを戻す
	}

	//登録数最大チェック。登録数が配列要素数と同じならtrue、それ以外ならfalseが戻る
	private boolean isMax() {
		if(this.count >= student.length) {//配列の要素数以上なら登録できない
			Io.msgln("登録数の上限に達しているため学生情報が登録できません");
			return true;
		}
		return false;//登録数が最大でなければfalseを戻す
	}

	//学籍番号検索
	private int searchPos(String stdNumber) {
		int pos = 0;
		//指定された学生番号を持つインスタンスを配列から探す
		while(pos < this.count && 
				!this.student[pos].getStdNumber().equals(stdNumber)) {
			pos++;
		}
		return pos;//要素番号を戻す(見つからなかった時はcountと同値が戻る)
	}

	//publicメソッド
	//メニュー表示
	public void printMenu() {
		title("学生情報管理システム");
		Io.msgln("現在の登録人数："+this.count+"人");
		for(int i = 0;i<this.MENU_ITEMS.length;i++) {
			Io.msg("("+ i +")"+this.MENU_ITEMS[i]+" ");
		}
		Io.msgln("");
	}

	//一覧表示メソッド
	public void list() {
		title("学生情報一覧");
		if(isZero()) return;//登録されていなければ処理を戻す
		for(int i = 0; i < this.count; i++) {
			Io.msgln("-".repeat(20)+"["+i+"]");//連番表示
			this.student[i].printInfo();//学生インスタンスのメソッドで情報を表示
		}

	}

	//登録
	public void regist() {
		title("学生情報登録");
		if(isMax()) return;//登録数が配列の要素数を超える場合は処理を中断
		Io.msgln("学生情報を登録します");
		String stdNumber = Io.inS("学籍番号＞");//学籍番号入力
		Io.msgln(stdNumber+"の登録を確認します...");
		int pos = searchPos(stdNumber);//入力された学籍番号を検索
		if(pos < this.count) {//入力された学籍が番号を検索
			Io.msgln(stdNumber+"は既に登録されているため中断します");
			return;
		}
		Io.msgln(stdNumber+"を登録します。残りの情報を入力してください");
		String name = Io.inS("氏名＞");
		int age = Io.inI("年齢＞");
		double height = Io.inD("身長＞");
		double weight = Io.inD("体重＞");
		this.student[this.count]= 
				new Student(stdNumber,name,age,height,weight);
		this.count++;
	}

	//削除
	public void unregist() {
		title("学生情報削除");
		if(isZero()) return;
		Io.msgln("システムから削除する学生の学籍番号を入力してください");
		String stdNumber = Io.inS("学籍番号＞");
		int pos = searchPos(stdNumber);
		if(pos >= this.count) {//posがcount以上になる場合は学籍番号が存在しない
			Io.msgln(stdNumber+"は見つかりませんでした");
			return;
		}
		//削除処理（ひとつ後ろのデータで上書きして消す）
		for(int i = pos;i < this.count-1;i++) {
			this.student[i] = this.student[i+1];
		}
		this.count--;
		Io.msgln(stdNumber+"を削除しました");
	}
	
	//検索
	public void search() {
		title("学生情報検索");
		if(isZero()) return;
		Io.msgln("システムから検索する学生の学籍番号を入力してください");
		String stdNumber = Io.inS("学籍番号＞");
		int pos = searchPos(stdNumber);
		if(pos >= this.count) {
			Io.msgln(stdNumber+"は見つかりませんでした");
			return;
		}
		this.student[pos].printInfo();//見つかった学生の情報を表示
	}





}
