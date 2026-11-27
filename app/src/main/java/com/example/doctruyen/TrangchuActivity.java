package com.example.doctruyen;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.SearchView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class TrangchuActivity extends AppCompatActivity {
    Toolbar toolbar;
    BottomNavigationView bottomNavigationViewMain;
    private RecyclerView rcvUser;
    private UserAdapter mUserAdapter;
    private List<Story> mListStory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trangchu);

        rcvUser = findViewById(R.id.rcv_user);
        mListStory = getListUser();
        getAllStoriesFromSqlite();
        mUserAdapter = new UserAdapter(this, mListStory);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        rcvUser.setLayoutManager(gridLayoutManager);
        rcvUser.setAdapter(mUserAdapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addControls();
        setSupportActionBar(toolbar);
    }

    void getAllStoriesFromSqlite() {
        try {
            MySQLiteHelper dbHelper = new MySQLiteHelper(this);
            List<Story> lst = dbHelper.getAllStories();
            mListStory.addAll(lst);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } {

        }

    }


    // 15 cau truyen cung
    private List<Story> getListUser() {
        List<Story> list = new ArrayList<>();
        list.add(new Story("Chí Tôn Tu La ", R.drawable.chitontula, "Thiên Phong Quốc, Nam Linh Quốc Giao Giới, Nam Linh Quốc Cửu Tuyền ngoài thành.\n" +
                "\n" +
                "Mấy chục vạn người mặc áo giáp màu đen quân sĩ tại Cửu Tuyền ngoài thành vận sức chờ phát động, đằng đằng sát khí.\n" +
                "\n" +
                "Cửu Tuyền chỗ cửa thành, ước chừng hai mươi vạn người khoác ngân giáp quân sĩ cưỡi chiến mã, tay cầm tuyết trắng trường đao trận địa sẵn sàng đón quân địch.\n" +
                "\n" +
                "Vì quân tướng lĩnh là một dáng người khôi ngô, khuôn mặt cương nghị nam tử trung niên, tay hắn nắm dài hơn một trượng màu đen chiến thương, vượt dưới cưỡi một thớt toàn thân Thanh Lân ngoại hình giống như ngựa yêu thú, Thanh Lân Độc Giác Mã, mắt sáng như đuốc, nhìn qua đối diện mấy chục vạn đại quân.\n" +
                "\n" +
                "Hắn gọi Mục Thiên, là cái này Cửu Tuyền thành thủ trên thành tướng, cũng là một Nguyên Đan Cảnh võ đạo cường giả.\n" +
                "\n" +
                "Thiên Vũ Đại Lục, cổ võ vi tôn, vạn nước san sát bách tộc tranh phong, địa vực rộng lớn mà không bờ bến.\n" +
                "\n" +
                "Người lấy công pháp thu nạp thiên địa linh khí, tu luyện tự thân nguyên khí, nguyên lực, căn cứ thể nội năng lượng mạnh yếu, Thái Cổ đến hiện tại võ đạo đám tiền bối cho cổ võ từ yếu đến mạnh lại phân chia cảnh giới.\n" +
                "\n" +
                "Thông Mạch Cảnh, Tử Phủ Cảnh, Ngưng Cương Cảnh, Nguyên Đan Cảnh về phần cảnh giới càng cao hơn, cái này Cửu Tuyền trong thành liền không có, mỗi cảnh lại phân Cửu Trọng Thiên.\n" +
                "\n" +
                "Tại Mục Thiên một bên, lại còn có một bộ dáng non nớt thiếu niên, hắn mày kiếm mắt sáng, mắt trái giữa lông mày có một đầu mặt sẹo, hai gò má góc cạnh rõ ràng ngày thường tuấn lãng, niên kỷ mặc dù tuổi trẻ, nhìn qua bất quá mười lăm mười sáu tuổi, bất quá trên thân lại là có một cỗ quân nhân thiết huyết chi khí.\n" +
                "\n" +
                "Kia áo giáp màu bạc mặc lên người, càng lộ ra oai hùng bất phàm.\n" +
                "\n" +
                "Mục Phong, Mục Thiên chi tử, Nam Linh Quốc nổi danh thiên tài, Mục gia thiên kiêu, thuở nhỏ đi theo phụ thân trong quân đội chinh chiến, mặc dù mới mười lăm tuổi, bất quá đã là một khai phách Tử Phủ, có được nguyên khí thiên tài, cảnh giới càng là đạt đến Tử Phủ Tam trọng tiểu thiên vị tu vi.\n" +
                "\n" +
                "Mục Phong nắm chặt trong tay quân thức chiến đao, nương theo tại phụ thân tả hữu, ánh mắt để lộ ra đồng niên người không có kiên định, đối mặt mấy chục vạn đại quân tâm không sợ hãi.\n" +
                "\n" +
                "Cửu Tuyền trên thành, một người mặc màu đen giao Long Vương bào nam tử trung niên lạnh lùng nhìn qua phía dưới, nhìn về phía Mục Thiên bóng lưng lúc, nhiều một tia âm lãnh ý cười.\n" +
                "\n" +
                "\"Mục Thiên, ai bảo ngươi đứng sai trận doanh, hôm nay, trách không được bản vương tâm ngoan \"\n" +
                "\n" +
                "Nam tử trung niên tự lẩm bẩm.\n" +
                "\n" +
                "\"Ô ~ \"\n" +
                "\n" +
                "Đối diện bảy tám chục vạn trong đại quân vang lên công kích kèn lệnh.\n" +
                "\n" +
                "\"Giết!\"\n" +
                "\n" +
                "Quân địch tướng lĩnh gầm lên giận dữ, lập tức mấy chục vạn đại quân lao nhanh mà đến, khí thế hùng hổ, một tiếng này chữ Sát vang vọng thiên vũ.\"Phong nhi, sợ sao?\"\n" +
                "\n" +
                "Mục Thiên nhìn qua mấy chục vạn tới lao nhanh đại quân, hỏi hướng về phía con trai mình Mục Phong.\n" +
                "\n" +
                "\"Cha, ta không sợ, ta Mục gia nam nhi, bảo vệ quốc gia, thà rằng tiến lên trước một bước chết, tuyệt không lui lại nửa bước sinh \"\n" +
                "\n" +
                "Mục Phong ngữ khí âm vang hữu lực nói.\n" +
                "\n" +
                "\"Ha ha, không hổ là ta Mục Thiên giống, các huynh đệ, các ngươi đâu, sợ sao?\"\n" +
                "\n" +
                "Mục Thiên lại đối phía sau mình hai mươi vạn quân nhân quát hỏi.\n" +
                "\n" +
                "\"Mục gia quân, không người sợ chết \"\n" +
                "\n" +
                "Hai mươi vạn tướng sĩ cầm súng gầm thét, thẳng thắn cương nghị.\n" +
                "\n" +
                "\"Tốt! Phạm nhà ta nước người, tội đáng tru, giết!\"\n" +
                "\n" +
                "Mục Thiên ra lệnh một tiếng, nâng thương gầm thét.\n" +
                "\n" +
                "\"Giết ~ \"\n" +
                "\n" +
                "Mục Phong kêu giết, hai mươi vạn Mục gia quân kêu giết, lập tức hai mươi vạn cưỡi chiến mã thẳng hướng đối diện mấy chục vạn người, cứ việc nhân số bên trên kém cách quá lớn, coi như bởi vì một nguyên nhân, cũng đủ để cho bọn hắn quên mất e ngại, nhiệt huyết chém giết.\n" +
                "\n" +
                "Sinh vì quân nhân, bảo vệ quốc gia!\n" +
                "\n" +
                "Ầm ầm ~!\n" +
                "\n" +
                "Lập tức hai chi dòng lũ sắt thép đụng vào nhau, đao kiếm giao tiếp tiếng vang triệt Vân Tiêu, tiếng la giết chấn thiên vang lên."));

        list.add(new Story("Chàng Rể Mạnh Nhất Lịch Sử", R.drawable.ch_ng_r_mnh_nht_lch_s, "Đây là một cái xem mặt thế giới, lớn lên xấu người nếu không có tiền, thậm chí liền sinh sản hậu đại quyền lực đều không có.\n" +
                "\n" +
                "Mà nếu lớn lên đặc biệt xấu người, cho dù có tiền cũng không có muội tử.\n" +
                "\n" +
                "Mà Thẩm Lãng, chính là một cái xấu đến liền sinh sản quyền đều không có nam nhân!\n" +
                "\n" +
                "……\n" +
                "\n" +
                "Đương nhiên, Thẩm Lãng xấu không phải trời sinh!\n" +
                "\n" +
                "Đã từng hắn siêu cấp siêu cấp soái, từ tiểu học bắt đầu liền có nữ sinh yêu thầm hắn, cuồng nhiệt mà theo đuổi hắn. Mà nghiêm trang hắn chỉ nghĩ phải hảo hảo học tập, ngạo kiều mà một lần lại một lần đem nữ sinh thư tình giao cho lão sư, đem nữ sinh đưa chocolate phân cho phòng ngủ nam sinh ăn, đem nữ sinh vì hắn điệp 999 chỉ ngàn hạc giấy ném vào thùng rác.\n" +
                "\n" +
                "Có lẽ là từ nhỏ đến lớn thích Thẩm Lãng nữ hài tử quá nhiều, khiến cho cha mẹ hắn cũng trở nên rụt rè làm ra vẻ lên, một mà lại mà giáo dục hắn cách này chút nữ hài tử xa một chút, ngươi hiện tại nhiệm vụ chính là hảo hảo học tập.\n" +
                "\n" +
                "Loại này tình hình vẫn luôn duy trì tới rồi 18 tuổi, kia một năm hắn niệm năm nhất, ở quốc nội tốt nhất y khoa đại học, hắn chẳng những xử nam thân còn ở, nụ hôn đầu tiên còn ở, thậm chí không có cùng nữ hài tử chân chính dắt qua tay.\n" +
                "\n" +
                "Phảng phất bỗng nhiên một ngày nào đó, có lẽ là không cẩn thận thấy được bạn cùng phòng laptop thượng thuần ái động tác phiến, lại có lẽ là không cẩn thận nhìn đến nào đó nữ lão sư ăn mặc váy ngắn ngồi xổm xuống bộ dáng. Hắn phát dục, cũng thức tỉnh, đối khác phái tràn ngập khát vọng, quyết định yêu đương.\n" +
                "\n" +
                "Yêu đương đối hắn mà nói, hẳn là một kiện lại nhẹ nhàng bất quá sự tình. Như vậy soái như vậy ưu tú hắn, chỉ cần chọn lựa một cái xinh đẹp nhất nữ sinh tiến lên nói làm ta bạn gái đi là được.\n" +
                "\n" +
                "Không sai, lựa chọn xinh đẹp nhất cái kia.\n" +
                "\n" +
                "Hắn mới 18 tuổi mà thôi, còn rất khó phân biệt cái gì là thú vị linh hồn, cho nên đương nhiên chỉ có thể chọn lựa xinh đẹp nhất bề ngoài cùng nhất nóng bỏng dáng người.\n" +
                "\n" +
                "Đến nỗi khả năng sẽ bị cự tuyệt? Không có khả năng, Thẩm Lãng lớn lên như vậy soái! Nam hài soái đến nào đó nghịch thiên trình độ, nữ sinh là không có khả năng cự tuyệt, tiểu s có lão công nhìn đến Kim Thành Vũ thời điểm còn cơ hồ muốn mất khống chế.\n" +
                "\n" +
                "Nhưng mà liền ở ngay lúc này, đáng sợ ngoài ý muốn đã xảy ra.\n" +
                "\n" +
                "Hắn ở làm thực nghiệm thời điểm cái chai nổ tung, độ dày không thấp axít phun hắn vẻ mặt, còn có nửa cái ngực.\n" +
                "\n" +
                "Soái khí tuyệt đỉnh gương mặt bị hủy, hắn từ thiên sứ biến thành ma quỷ, xấu đến làm người không dám nhìn đệ nhị mắt, so 《 Paris thánh mẫu viện 》 tạp tây mạc nhiều còn muốn xấu, đó là một trương làm người cơ hồ phải làm ác mộng mặt.\n" +
                "\n" +
                "Thẩm Lãng từ người gặp người thích, biến thành người gặp người sợ, cơ hồ không có nữ sinh dám ở hắn trên mặt ánh mắt dừng lại vượt qua hai giây.\n" +
                "\n" +
                "Vì thế, hắn mất đi giao phối quyền!\n" +
                "\n" +
                "……\n" +
                "\n" +
                "Triệu lão sư 《 động vật thế giới 》 nhất thường xuyên xuất hiện một câu chính là: Mùa xuân tới, lại đến giao phối mùa. Xem cái này tiết mục cho người ta một loại cảm giác, phảng phất sở hữu động vật phấn đấu cả đời chính là vì giao phối, khi còn nhỏ Thẩm Lãng đối này mắng chi lấy mũi.\n" +
                "\n" +
                "Nhưng sau khi lớn lên lại phát hiện, này nguyên lai là thiên nhiên chân lý. Không chỉ có động vật là như thế này, người cũng như thế!\n" +
                "\n" +
                "Thẩm Lãng đã mất đi tuấn mỹ soái khí bề ngoài, vì trọng hoạch nữ nhân ưu ái, hắn liền lựa chọn trở thành một cái cao thượng linh hồn.\n" +
                "\n" +
                "Nghiên cứu sinh tốt nghiệp sau hắn không có tiếp tục niệm tiến sĩ, cũng không có lựa chọn lưu tại đại học phụ thuộc bệnh viện, mà là đi nhất gian khổ biên cương.\n" +
                "\n" +
                "Chi viện biên cương mười năm, hắn cứu người vô số, đạt được vô số vinh dự, nhưng mà như cũ không có nữ nhân thích hắn.\n" +
                "\n" +
                "Hắn cảm thấy chính mình làm tốt lắm không đủ, còn không đủ với quang mang bắn ra bốn phía.\n" +
                "\n" +
                "Vì thế, hắn quyết định làm chính mình trở nên càng thêm cao thượng, tốt nhất cao thượng đến làm người quên rớt hắn xấu xí đáng sợ gương mặt. Hắn lựa chọn đi càng thêm nguy hiểm càng thêm gian khổ Châu Phi, chiến hỏa bay tán loạn quốc gia, mỗi ngày ngốc tại liên thủ thuật thất đều không có lều trại bệnh viện.\n" +
                "\n" +
                "Ở chiến loạn Châu Phi mỗ quốc, hắn ước chừng ngây người mười năm.\n" +
                "\n" +
                "Hắn đạt được càng nhiều vinh dự, hơn nữa là Liên Hiệp Quốc ban phát vinh dự. Hắn mỗi một ngày đều ở trị bệnh cứu người, mỗi một ngày đều ở phẫu thuật.\n" +
                "\n" +
                "Hắn danh dương trong ngoài nước, trở thành cờ xí giống nhau nhân vật, trở thành phấn đấu, hy sinh, phụng hiến đại danh từ.\n" +
                "\n" +
                "Hắn xấu xí gương mặt thượng rất nhiều báo chí tạp chí, có rất nhiều nữ nhân kính ngưỡng hắn, nhưng như cũ không có một nữ nhân thích hắn, hơn bốn mươi tuổi hắn như cũ cô độc một mình.\n" +
                "\n" +
                "Chờ đến cha mẹ rời đi thời điểm, hắn liền càng thêm cô độc.\n" +
                "\n" +
                "Hắn như cũ mỗi ngày công tác mười mấy giờ, cứu tử phù thương trở thành quán tính.\n" +
                "\n" +
                "Lãnh đạo phi thường quan tâm hắn, vì giải quyết hắn chung thân đại sự, tìm một cái nghèo khó khu vực mỹ lệ nữ hộ sĩ cùng hắn nói đối tượng, cái này nữ hộ sĩ thực thuần phác, hơn nữa cũng thực sùng bái Thẩm Lãng."));



        list.add(new Story("Mashle", R.drawable.mashle, "Trong thế giới của Mashle, mọi người đều sở hữu phép thuật, và những ai không có phép thuật sẽ bị xã hội coi là vô dụng, thậm chí bị truy đuổi. Mash Burnedead là một cậu thanh niên không có phép thuật nhưng lại sở hữu sức mạnh cơ bắp khủng khiếp nhờ vào quá trình tập luyện thể chất cực kỳ nghiêm ngặt.\n" +
                "\n" +
                "Mash sống ẩn dật trong rừng cùng cha nuôi Regro Burnedead để tránh bị phát hiện. Một ngày nọ, khi Mash xuống thị trấn mua bánh su kem (vì cậu cực kỳ thích món này), cậu vô tình gây chú ý với lực lượng thi hành pháp luật của vương quốc. Một trong những quan chức phép thuật, Brad Coleman, phát hiện ra Mash không có dấu hiệu phép thuật trên mặt (dấu hiệu này chứng minh một người có khả năng sử dụng phép thuật) và quyết định bắt cậu.\n" +
                "\n" +
                "Tuy nhiên, Brad nhanh chóng nhận ra Mash không phải là một con mồi dễ xơi. Cậu có thể chặn đứng những đòn tấn công phép thuật bằng... cơ bắp! Khi Brad tấn công bằng phép thuật, Mash chỉ dùng tay không đập bay những quả cầu lửa như không có gì xảy ra. Sau đó, cậu còn dùng sức mạnh vật lý để nghiền nát cây đũa phép của Brad, khiến hắn choáng váng.\n" +
                "\n" +
                "Thấy vậy, Brad đưa ra một thỏa thuận: nếu Mash có thể vào Học viện Phép thuật Easton và trở thành \"Thần Thánh Nhãn\" – danh hiệu chỉ dành cho những pháp sư xuất sắc nhất – thì hắn sẽ bỏ qua việc Mash không có phép thuật. Mash đồng ý vì cậu muốn tiếp tục cuộc sống yên bình với cha nuôi (và ăn bánh su kem).\n" +
                "\n" +
                "Mash đến Học viện Phép thuật Easton để tham gia kỳ thi tuyển sinh. Dù không có phép thuật, cậu vẫn quyết tâm vượt qua bằng… cơ bắp!\n" +
                "\n" +
                "Ngay từ khi bước vào trường, Mash đã gây chú ý với sự \"ngố tàu\" của mình. Cậu gặp Lemon Irvine, một thí sinh nữ, và Lance Crown, một ứng viên tài năng nhưng có vẻ lạnh lùng. Giám khảo chính của kỳ thi là Wahlberg Baigan, hiệu trưởng Học viện, và Claude Lucci, một giám khảo khó tính.\n" +
                "\n" +
                "Bài kiểm tra đầu tiên yêu cầu thí sinh mở cánh cửa bị khóa bằng phép thuật. Trong khi những người khác dùng phép để mở, Mash chỉ đơn giản là… bóp nát tay cầm rồi mở cửa. Điều này khiến giám khảo Claude tức điên vì nghĩ Mash đang chế giễu bài kiểm tra.\n" +
                "\n" +
                "Bài kiểm tra thứ hai là viết tên lên giấy bằng phép thuật. Mash không có ma lực, nhưng cậu dùng… tốc độ siêu phàm để tự viết trước khi giám khảo kịp nhận ra.\n" +
                "\n" +
                "Ở bài kiểm tra cuối cùng, thí sinh phải chiến đấu với một con quái vật phép thuật. Lemon gặp nguy hiểm, nhưng Mash lao đến cứu cô bằng cách… đấm văng quái vật chỉ với một cú đấm!\n" +
                "\n" +
                "Claude tức giận, cho rằng Mash gian lận, nhưng hiệu trưởng Wahlberg lại ấn tượng với cậu. Ông quyết định chấp nhận Mash vào trường, và Mash chính thức trở thành học sinh Học viện Phép thuật Easton – dù cậu chẳng có tí phép thuật nào!"));


        list.add(new Story("One Punch Man", R.drawable.one_punch_man_png, "Câu chuyện bắt đầu với cảnh một thành phố đang bị quái vật tấn công. Một con quái vật khổng lồ màu tím, Vaccine Man, xuất hiện, tự nhận mình là sinh vật được Trái Đất sinh ra để tiêu diệt loài người vì họ đã hủy hoại môi trường. Hắn bắt đầu phá hủy mọi thứ, khiến người dân hoảng loạn.\n" +
                "\n" +
                "Khi mọi thứ tưởng chừng vô vọng, một người đàn ông hói đầu mặc bộ đồ bó sát vàng với áo choàng trắng xuất hiện – Saitama. Hắn cười nhạo Saitama và hỏi danh tính của anh. Saitama chỉ đáp đơn giản: \"Ta là một anh hùng chỉ để cho vui.\"\n" +
                "\n" +
                "Vaccine Man điên tiết, biến thành một quái vật khổng lồ với sức mạnh hủy diệt kinh hoàng. Nhưng trước khi hắn kịp làm gì… Saitama tung một cú đấm duy nhất, khiến hắn nổ tung ngay lập tức! Không hoành tráng, không đấu đá căng thẳng – chỉ một đấm là xong.\n" +
                "\n" +
                "Sau đó, Saitama về nhà, chán nản vì không còn cảm giác phấn khích khi chiến đấu. Anh nhớ lại quá khứ: ba năm trước, anh từng là một người bình thường, không có gì đặc biệt. Một ngày nọ, anh cứu một cậu bé khỏi một con quái vật tên Crablante. Chính khoảnh khắc đó khiến anh quyết định trở thành anh hùng.\n" +
                "\n" +
                "Để đạt được sức mạnh, Saitama tập luyện 100 lần hít đất, 100 lần gập bụng, 100 lần squat và chạy 10km mỗi ngày… suốt 3 năm. Kết quả? Anh hói đầu nhưng lại trở thành người mạnh nhất – đánh bại mọi kẻ thù chỉ với một đấm.\n" +
                "\n" +
                "Với cảnh một thành phố khác bị phá hủy bởi hai quái vật khổng lồ – một gã khổng lồ to lớn tên Beefcake và anh trai hắn, một nhà khoa học thiên tài tên Fukegao. Fukegao đã biến Beefcake thành một sinh vật khổng lồ bằng thí nghiệm, biến hắn thành kẻ mạnh nhất thế giới (ít nhất là hắn nghĩ vậy).\n" +
                "\n" +
                "Beefcake bắt đầu phá hủy tất cả mọi thứ xung quanh. Fukegao chỉ huy hắn tiêu diệt bất cứ ai cản đường. Nhưng ngay khi Fukegao đang hướng dẫn Beefcake tấn công thành phố tiếp theo, Beefcake lỡ tay đập chết anh trai mình chỉ vì quên mất hắn đang ngồi trên vai! \uD83E\uDD23\n" +
                "\n" +
                "Đúng lúc này, Saitama xuất hiện. Beefcake lao đến định đập nát anh, nhưng Saitama nhảy lên đầu hắn và đấm một phát, khiến Beefcake nổ tung thành từng mảnh.\n" +
                "\n" +
                "Sau trận chiến, Saitama lại tiếp tục rơi vào trạng thái chán nản: Dù đánh bại tất cả kẻ thù, nhưng anh chẳng còn cảm giác phấn khích nào cả. Không ai có thể đấu lại anh, không có thử thách nào xứng đáng.\n" +
                "\n" +
                "Trong khi đó, một nhân vật mới xuất hiện: Genos, một cyborg bí ẩn. Anh ta đang chiến đấu với một con bọ máy sinh học – Mosquito Girl, một con quái vật hút máu điều khiển đàn muỗi để tấn công con người.\n" +
                "\n" +
                "Genos có vẻ mạnh mẽ, nhưng Mosquito Girl cũng rất nguy hiểm. Tuy nhiên, đúng lúc cô ta sắp giết Genos, Saitama xuất hiện… và vỗ chết cô ta chỉ với một cú tát! \uD83D\uDE06\n" +
                "\n" +
                "Genos nhìn thấy sức mạnh khủng khiếp của Saitama và lập tức quỳ xuống, cầu xin Saitama nhận anh làm đệ tử!\n" +
                "\n" +
                "Để cho chúng ta đem ( One Punch Man ) thời gian tuyến phát về năm năm trước.\n" +
                "\n" +
                "Một năm kia, Tatsumaki mới 23 tuổi.\n" +
                "\n" +
                "Một năm kia, Saitama mới 20 tuổi.\n" +
                "\n" +
                "Một năm kia, Fubuki mới 18 tuổi.\n" +
                "\n" +
                "Chúng ta cố sự liền từ một năm này cuối tuần Khuyến Mãi siêu thị lão bản trên thân nói lên.\n" +
                "\n" +
                "Làm làm một cái chính đang mà sống lưu giữ mà phấn đấu khổ bức 8x, Trần Luân cùng trăm vạn Xuyên Việt Đại Quân một dạng, rất là may mắn rút trúng vượt qua giải thưởng, đi vào ( One Punch Man ) thế giới.\n" +
                "\n" +
                "Bất quá, đó cũng không phải Saitama đã đột phá hạn chế khí thời đại, nhất quyền bạo một đồ dưa hấu diệt sát quái nhân thời đại, mà chính là 5 trước, này anh hùng hiệp hội cơ chế dần dần trở nên thành thục, anh hùng số lượng chậm rãi ổn định lại thời đại, nhưng là, quái nhân số lượng nhưng không có bởi vì là anh hùng chức nghiệp đi săn mà có chút giảm bớt dấu hiệu, ngược lại trở nên càng ngày càng nghiêm trọng.\n" +
                "\n" +
                "Rất không may.\n" +
                "\n" +
                "Không có cùng trăm vạn Xuyên Việt Đại Quân một dạng trở thành mỗ một thiên tài hoặc là phế vật, mà là trở thành một người bình thường, không phải là quái nhân cũng không phải anh hùng, vẻn vẹn một vòng mạt Khuyến Mãi siêu thị lão bản.\n" +
                "\n" +
                "Nói lên cái này Khuyến Mãi siêu thị, thực cũng chính là so Cửa hàng giá rẻ hơi lớn một điểm, Trần Luân ở chỗ này có tên mới —— Axel siêu thị lão bản; ở chỗ này có một cái thân phận mới —— siêu thị lão bản kiêm thu ngân viên kiêm hướng dẫn mua viên kiêm vệ sinh sạch sẽ viên.\n" +
                "\n" +
                "Mặc dù nhưng cái thân phận này không phải rất lợi hại lý tưởng, cách mình mộng tưởng có cách xa vạn dặm, nhưng là, Trần Luân cũng chính là Axel vẫn là rất thỏa mãn. Ở chỗ này không cần vì an thân lập mệnh phòng trọ phát sầu —— đã có một cái siêu thị, lầu một là bán trận, còn có một cái lầu nhỏ là mình ngủ rửa mặt địa phương. Ở chỗ này không cần vì nuôi sống gia đình công tác phát sầu —— siêu thị là mình, mà lại một người ăn no cả nhà không đói bụng.\n" +
                "\n" +
                "Hôm nay, Axel giống như là thường ngày, mở ra siêu thị nhiều năm Nguyên Lão —— cánh cửa xếp, dùng một cây rỉ sét thiết côn đang tốn sức đem cánh cửa xếp cho chống đi tới. Mà cánh cửa xếp giống như là chưa tỉnh ngủ, phát ra \"Kẽo kẹt kẽo kẹt\" cực không tình nguyện rú thảm.\n" +
                "\n" +
                "\"Chờ ca kiếm tiền, liền đổi một bộ mới cánh cửa xếp, ngươi liền có thể thọ hết chết già, qua Nhà Bảo Tàng, lão gia gia!\" Cuối cùng, dùng đến bú sữa kình, đem cánh cửa xếp đội lên một nửa vị trí, mà vừa vừa lộ ra cái này không đủ một mét đứng không, thế mà từ bên ngoài chui qua đến một thiếu niên.\n" +
                "\n" +
                "\"Axel đại ca, ngươi vẫn là giống thường ngày như thế đúng giờ mở cửa.\" Thiếu niên có một đầu tóc đen thui, tuổi chừng là 20 tuổi bộ dáng, bộ dáng rất là Thanh Tú, trong tay còn mang theo một cái Trúc Lam.\n" +
                "\n" +
                "Có thể không đúng giờ sao?\n" +
                "\n" +
                "Tại cái kia Địa Cầu, ca có thể là mỗi ngày sáu điểm đúng giờ rời giường vừa sớm xe tuyến, không phải vậy, đi làm giờ cao điểm đến chặn ngươi muốn chết.\n" +
                "\n" +
                "\"Nguyên lai là Saitama Kun a, hôm nay lại sớm như vậy tới, muốn mua chút gì a? Ta nơi này chính là hàng đẹp giá rẻ nha!\" Axel những lời này không thông qua đầu não liền có thể sao chép được.\n" +
                "\n" +
                "Saitama năm nay 20 tuổi, tốt nghiệp trung học về sau ngay tại nhà không có việc gì bên trong, túng quẫn điều kiện kinh tế, để hắn không thể không mỗi ngày đếm trên đầu ngón tay sinh hoạt, đối với cuối tuần Khuyến Mãi là tình hữu độc chung. Bĩu bĩu môi, rất lợi hại hiển nhiên hắn đối Axel hàng đẹp giá rẻ cái từ ngữ này dụng pháp rất là bất mãn, hắn càng có khuynh hướng sử dụng một cái từ trái nghĩa. Mà Axel cái này siêu thị, hắn dưới tình huống bình thường chỉ có một cái thời gian đoạn mới có thể đến —— cái kia chính là cuối tuần Khuyến Mãi thời điểm.\n" +
                "\n" +
                "Hắn đi thẳng tới sinh tươi khu, đem từng cái trứng gà bỏ vào chính mình trong giỏ trúc, \"Axel đại ca, ngày hôm qua cái trứng gà siêu phàm đến con đường này sự tình, ngươi còn nhớ chứ?\"\n" +
                "\n" +
                "\"Cái gì trứng gà siêu phàm, rõ ràng cũng là trứng gà quái nhân. Ngươi nói là, hắn hôm qua qua đầu đường Đệ Nhất Gia siêu thị qua uy hiếp siêu thị lão bản Jarvis, không cho phép lại bán trứng gà chuyện này a?\" Axel rốt cục đem cánh cửa xếp cho đẩy lên qua, chà chà trên trán mồ hôi, đem cây kia rỉ sét thiết côn cho cẩn thận từng li từng tí đặt ở cột cửa nơi hẻo lánh, hoàn toàn không có để ý cười nói, \" cũng là một cái dài giống như là trứng gà quái nhân thôi,\n" +
                "\n" +
                "Ta muốn a, vừa gõ liền phá, sau đó đầy đất đều là trứng gà vàng, hắc hắc.\"\n" +
                "\n" +
                "Quái nhân.\n" +
                "\n" +
                "Là ( One Punch Man ) thế giới bên trong đặc thù sản phẩm, dùng tiến hóa nhà người sáng lập lời nói tới nói —— cái kia chính là từ bỏ nhân loại hình thái, đối địch với nhân loại quái vật.\n" +
                "\n" +
                "Giản lược đan trên ý nghĩa tới nói, điều này cũng không có gì sai. Mà lại, tuyệt đại đa số quái nhân đều có được tướng mạnh hơn nhân loại chiến đấu lực, đối với nhân loại sinh tồn cấu thành nhất định uy hiếp.\n" +
                "\n" +
                "Mà cái này trứng gà quái nhân, nghe nói là một cái cực yêu thích trứng gà người, vì bảo vệ trứng gà không bị nhân loại dùng ăn, mà từ nhân loại \"Tiến hóa\" trở thành trứng gà quái nhân. Mà cả người ngoại hình cũng phát sinh cự đại biến hóa, tựa như là một cái thẳng đứng lên, có được tứ chi trứng gà.\n" +
                "\n" +
                "Trứng gà quái nhân cái này khôi hài ngoại hình, để hắn ngày đầu tiên xuất hiện tại trên con đường này, đồng thời uy hiếp Jarvis không cho phép bán trứng gà thời điểm, liền trở thành con đường này trò cười, mà Axel tự nhiên cũng là nghe nói, hắn còn nhìn người hiểu chuyện vỗ xuống đến ảnh chụp, để hắn cười chỉnh một chút một ngày. Nghĩ đến đây không phải là lăn trên mặt đất, mà chính là hai cây tinh tế bắp chân chống đỡ một cái cự đại trứng gà đang di động tạo hình, hắn lần nữa nhịn không được cười ha hả.\n" +
                "\n" +
                "\"Nói là nói như vậy, nhưng là, ngươi biết, ta luôn luôn lên so ngươi còn sớm, mà ta luôn luôn ưu trước tiên nghĩ Jarvis cửa tiệm kia mặt mua mua đồ a?\" Nói đến đây thời điểm, Saitama ngẩng đầu, dùng cực kỳ phức tạp ánh mắt nhìn lấy Axel.\n" +
                "\n" +
                "Axel nhất thời cảm thấy một tia không ổn, Saitama thời gian giống như đồng hồ sinh học đồng dạng chính xác, mà lại đối cùng một việc lặp lại lặp lại lại một lần nữa cũng sẽ không phiền chán, sắc mặt trong lúc đó đại biến, \"Chẳng lẽ, hôm nay ngươi đi qua Jarvis siêu thị?\"\n" +
                "\n" +
                "Saitama gật gật đầu.\n" +
                "\n" +
                "\"Có thấy hay không một chỗ nát Vỏ trứng?\" Axel cười hắc hắc, nỗ lực để cho mình nhìn rất là lạc quan.\n" +
                "\n" +
                "Saitama lắc đầu, \"Nói cho đúng, ta nhìn thấy một cái rơi xuống đất cửa sổ thủy tinh bị cưỡng ép đâm vào một cái hình bầu dục lỗ hổng, sau đó này cương hóa pha lê bã vụn đầy đất đều là.\"\n" +
                "\n" +
                "Axel sắc mặt bắt đầu biến thành màu đen.\n" +
                "\n" +
                "\"Tiếp theo, ta từ nơi này lỗ hổng hướng bên trong nhìn xem, ngươi đoán ta thấy cái gì?\" Saitama đột nhiên hỏi.\n" +
                "\n" +
                "\"Cái...cái gì?\" Axel rõ ràng đã bắt đầu mồm miệng không linh hoạt, mà lại, sắc mặt so vừa rồi càng thêm khó coi, hắn giống như có lẽ đã dự liệu được càng hỏng bét kết quả.\n" +
                "\n" +
                "\"Ai.\" Saitama trước thở dài một tiếng, UU đọc sách vạn uu K An SHu. NE sau đó từ hoa quả khu lấy tới một khỏa bồ đào, đặt ở tay mình tâm, sau cùng song chưởng vỗ. Nhất thời, viên kia bồ đào bị đập một cái nát nhừ, bẹp, nước chảy ngang, \"Nhìn thấy à, Jarvis hạ tràng chính là như vậy, hắn đã dẹp.\"\n" +
                "\n" +
                "\"Ừng ực. . .\" Axel làm nuốt xuống một ngụm nước miếng.\n" +
                "\n" +
                "\"Ta đã hướng anh hùng hiệp hội báo cáo chuyện này , bất quá, từ ở hiện tại vô pháp truy tung đến trứng gà quái nhân tung tích, mà không có đem chuyện nào liệt vào 'Khẩn cấp tình thế ', mà chính là đem chuyện nào cho 'Thiếp bảng' . Lúc nào giải quyết, liền khó nói.\" Saitama tiếp tục nói.\n" +
                "\n" +
                "Khẩn cấp tình thế cùng thiếp bảng tình thế, là anh hùng hiệp hội căn cứ quái nhân phá hư tình huống mà chế định khẩn cấp dự án, một khi liệt vào khẩn cấp tình thế, như vậy anh hùng hiệp hội hội căn cứ đối quái nhân thực lực phán đoán, lập tức phái ra tương ứng chiến đấu lực anh hùng hoặc anh hùng đoàn đội tiến hành đi săn. Nếu như lần liệt vào thiếp bảng tình thế lời nói, như vậy, cái này sự thái tình huống đem sẽ xuất hiện tại anh hùng hiệp hội \"Đi săn bảng\" bên trên, nếu như một vị nào đó anh hùng hoặc mỗ anh hùng đoàn đội có hứng thú , có thể tự hành đi săn, sau khi hoàn thành đi hướng anh hùng hiệp hội báo cáo nhận lấy tương ứng khen thưởng, tương đối mà nói, chấp hành tốc độ chậm chạp. Lấy hiện tại thời đại quái nhân ẩn hiện tần suất đến xem, đừng nói là thiếp bảng tình thế, liền liền nhiều khi khẩn cấp tình thế đều không thể tìm tới đầy đủ số lượng anh hùng qua ứng đối.\n" +
                "\n" +
                "Nói trắng ra, hiện tại con đường này nhằm vào cái này trứng gà quái nhân, ở vào, tự sanh tự diệt trạng thái.\n" +
                "\n" +
                "Axel nhìn xem chính mình cả ngăn tủ đủ loại kiểu dáng trứng gà, đây chính là siêu thị chủ yếu nguồn kinh tế a. Sau đó, hắn lại nhìn một chút kỳ trong tay ngọc viên kia bị đập dẹp bồ đào, làm nuốt từng ngụm từng ngụm nước, hắn cũng không muốn bước Jarvis theo gót.\n" +
                "\n" +
                "Trăm năm còn là hồng trần khách, tuế nguyệt vô thường tẩy tiền danh"));


        list.add(new Story("One Piece", R.drawable.one_piece, "\"Bắt hắn lại.\"\n" +
                "\n" +
                "\"Joy Boy, ngươi mơ tưởng chạy thoát.\"\n" +
                "\n" +
                "\"Nhanh nhanh nhanh, phát hiện tội ác hậu duệ Joy Boy, thỉnh cầu trợ giúp, hắn còn có đồng bọn.\"\n" +
                "\n" +
                "\"Cộc cộc cộc đát.\"\n" +
                "\n" +
                "Kìm lòng không được lui lại lưng tựa ẩm ướt vách tường, cặp kia con mắt màu đỏ ngòm bên trong đều là âm trầm.\n" +
                "\n" +
                "Nhưng luận tốc thành mạnh lên vẫn phải là ăn Trái Ác Quỷ, tỉ như hệ Logia.\n" +
                "\n" +
                "Có lẽ thiên phú dị bẩm chính là mình kim thủ chỉ.\n" +
                "\n" +
                "Gatling, xung phong súng, súng ngắn, súng trường các loại hiện đại vũ khí nóng bật hết hỏa lực, lít nha lít nhít đạn trút xuống mà đến, mạnh mẽ đẩy lưng làm cho Babylonian · Chameleone cả trái tim nhảy cổ họng, cảnh sắc chung quanh đang nhanh chóng rút lui.\n" +
                "\n" +
                "Thậm chí để chính mình sở tại Babylonian gia tộc nâng cao một bước.\n" +
                "\n" +
                "Người là nửa năm trước mặc, vừa lên đến liền là tiểu quý tộc bắt đầu.\n" +
                "\n" +
                "Nhớ kỹ nửa năm trước hắn còn tại may mắn kém chút cuốn vào tình tay ba, may mắn lúc đầu nhìn qua School Days, cho nên quả quyết lựa chọn rời khỏi, dù sao thế giới nhiều nữ nhân như vậy luôn có phù hợp mình, không cần thiết đem quan hệ khiến cho phức tạp như vậy.\n" +
                "\n" +
                "Hiện tại Chính Phủ Thế Giới như nhật trùng thiên, đánh bại Cổ đại vương quốc về sau đã là thỏa thỏa thế giới bá chủ, tại thời kỳ này cùng Chính Phủ Thế Giới là địch đơn giản liền là châu chấu đá xe.\n" +
                "\n" +
                "Người bình thường đều biết xu lợi tránh hại, huống chi là hắn.\n" +
                "\n" +
                "\"Joy Boy a!\"\n" +
                "\n" +
                "\"Ta thế nhưng là Hải tặc Joy Boy, mơ tưởng đuổi kịp ta.\"\n" +
                "\n" +
                "Thế giới rất lớn, làm sao hết lần này tới lần khác trùng hợp bị mình gặp gỡ, xác suất này có phải hay không quá lớn điểm.\n" +
                "\n" +
                "Tại cái này vĩ lực quy về bản thân, cá thể liền có thể siêu phàm nhập thánh hỗn loạn thời đại, mạnh lên là duy nhất có thể thay đổi vận mệnh cùng để cho mình tự do cũng duy trì địa vị cùng tài phú cam đoan.\n" +
                "\n" +
                "Nếu như bị tuyển chọn Trái Ác Quỷ sẽ chủ động tìm tới, nếu là không coi trọng, coi như bố trí xuống thiên la địa võng tìm cả một đời cũng tìm không thấy.\n" +
                "\n" +
                "Phàm là nhìn thấy Chameleone thủ vệ, nữ bộc, quản gia, nô lệ các loại, tất cả đều hai đầu gối quỳ xuống chôn sâu lấy đầu, thẳng đến Chameleone bóng lưng hoàn toàn biến mất.\n" +
                "\n" +
                "Trừ cái đó ra còn có một số phương thức tu luyện, tỉ như cùng Rokushiki tương tự các loại thể kỹ, còn có rất nhiều chủng tộc khác kỹ xảo chiến đấu, cộng thêm Busoshoku Haki, Kenbunshoku Haki, kiếm đạo các loại.\n" +
                "\n" +
                "Tướng mạo còn cùng 800 năm sau Monkey D. Luffy cực kỳ tương tự.\n" +
                "\n" +
                "Trong vòng nửa năm.\n" +
                "\n" +
                "Liền là xuyên quá sớm.\n" +
                "\n" +
                "Joy Boy phảng phất là cái lắm lời, khóe miệng đều nhanh ngoác đến mang tai, trên mặt đều là cởi mở cùng nhiệt tình, cũng tay chân vũ đạo vì Chameleone nhấn mạnh Hải tặc ý nghĩa.\n" +
                "\n" +
                "\"Chameleone đại nhân.\"\n" +
                "\n" +
                "Hiện tại là Vua Hải Tặc trống không một trăm năm thời kỳ, tại Nerona · Im dẫn đầu dưới, hai mươi vị Vương tạo thành liên minh thành công đánh bại Cổ đại vương quốc, cũng kiến lập Chính Phủ Thế Giới.\n" +
                "\n" +
                "Còn chủng tộc khác nhau.\n" +
                "\n" +
                "Chameleone một chữ đều không có nghe lọt.\n" +
                "\n" +
                "Joy Boy nhếch miệng cười cười, tay phải ấn lấy sau gáy của chính mình, tâm tình hiển nhiên rất không tệ, bởi vì hắn rất ít nhìn thấy có thể để mắt bình dân quý tộc.\n" +
                "\n" +
                "Tại ánh nắng chiếu rọi xuống, lâu đài tảng đá mặt ngoài lóe kim quang, cho người ta một loại như mộng ảo cảm giác.\n" +
                "\n" +
                "Liền là thân cao không đồng dạng.\n" +
                "\n" +
                "Sau lưng một đoàn thân mang đồ vét hoặc áo giáp nhân viên chính phủ cũng dần dần trở thành điểm đen.\n" +
                "\n" +
                "\"Thật là một cái kỳ quái quý tộc tiểu ca.\"\n" +
                "\n" +
                "Trọng yếu nhất chính là mình mời rượu vậy mà đạt được đáp lại.\n" +
                "\n" +
                "Nếu như xuyên qua đến One Piece thế giới có lựa chọn, phàm là có chút đầu óc đều sẽ tuyển Thiên Long Nhân bắt đầu, mà không phải cái gọi là Hải quân, Hải tặc, quân cách mạng.\n" +
                "\n" +
                "Trở lại gian phòng của mình lúc đã có mười vị nữ bộc chờ đợi, thanh xuân dào dạt, phong tình vạn chủng, gợi cảm vũ mị đều có.\n" +
                "\n" +
                "Chameleone tâm chết.\n" +
                "\n" +
                "Thế nào lại là Joy Boy, hiện tại thế nhưng là Chính Phủ Thế Giới trọng yếu tội phạm truy nã, số tiền thưởng cao tới một trăm triệu, ở thời đại này một trăm triệu đã không ít.\n" +
                "\n" +
                "Nên dùng Chameleone cũng không có khách khí.\n" +
                "\n" +
                "Xã hội lệ khí nặng như vậy.\n" +
                "\n" +
                "Đáng tiếc cũng không biết là năng lực gì.\n" +
                "\n" +
                "Cũng không có cái kia mang tính tiêu chí Mũ Rơm cùng khóe mắt vết sẹo, khó trách ngay từ đầu sẽ nhìn nhầm, mấu chốt cái này cùng trong lệnh truy nã diện mạo hoàn toàn không đáp.\n" +
                "\n" +
                "\"Ha ha ha —— \"\n" +
                "\n" +
                "Một tòa chiếm diện tích cực lớn nguy nga lâu đài xuất hiện tại Chameleone trong tầm mắt, cao lớn vách tường, kiên cố cửa thành, nhỏ hẹp cửa sổ cùng bén nhọn ngọn tháp, đều lộ ra được sự lãnh khốc cùng uy nghiêm.\n" +
                "\n" +
                "Xúi quẩy.\n" +
                "\n" +
                "Dưới mắt đang tại bàn tay lớn khoát phủ thanh lý Cổ đại vương quốc cùng một chút kẻ phản loạn lịch sử vết tích.\n" +
                "\n" +
                "Nào đó đầu u ám cổ xưa trong ngõ nhỏ, Chameleone hô hấp có chút tăng thêm, nhìn xem nam nhân ở trước mắt thanh âm không hiểu mang một ít lạnh run \"Bọn hắn vừa mới gọi ngươi là gì?\"\n" +
                "\n" +
                "Chỉ là nô lệ liền một nắm lớn.\n" +
                "\n" +
                "Chameleone ép buộc mình tỉnh táo lại, xác nhận qua ánh mắt chơi không lại Joy Boy, không phải hắn nhất định sẽ bắt lấy giao cho Chính Phủ Thế Giới.\n" +
                "\n" +
                "Khoan hãy nói.\n" +
                "\n" +
                "\"Dọa ta một hồi.\"\n" +
                "\n" +
                "Thật sự là số mệnh.\n" +
                "\n" +
                "\"Rượu còn không có uống xong, chúng ta lại tìm một chỗ thế nào?\"\n" +
                "\n" +
                "Chí ít thân là con một Chameleone hưởng thụ lấy địa vị cực cao cùng tài phú, cẩm y ngọc thực hô phong hoán vũ đều là cơ bản nhất.\n" +
                "\n" +
                "Bên người cũng không có nắm nô lệ.\n" +
                "\n" +
                "Đến cùng là cái nào súc sinh vẽ tay truy nã chân dung, trừu tượng đến hoàn toàn liền là hai người.\n" +
                "\n" +
                "Nếu không mình không có khả năng nhận không ra.\n" +
                "\n" +
                "Sớm biết là cái đồ chơi này, kính mình rượu thời điểm liền không nên uống, hiện tại chỉ có thể cầu nguyện Chính Phủ Thế Giới sẽ không hiểu lầm.\n" +
                "\n" +
                "Chameleone đã thích ứng Babylonian gia tộc con một thân phận, ở một bên hưởng thụ quyền lực cùng tài phú xa hoa lãng phí sinh hoạt bên ngoài, còn vận dụng một chút tiền tài cùng quyền thế đang thu thập mạnh lên phương pháp."));



        list.add(new Story("Naruto", R.drawable.naruto, "Làng Lá, đêm khuya.\n" +
                "\n" +
                "Cửa hàng quan môn, nhà đèn dập tắt, phố lớn ngõ nhỏ không có một ai.\n" +
                "\n" +
                "Chỉ có một vị 3 tuổi hoàng mao tiểu hài, trên đường ngáp một cái đi dạo lung tung.\n" +
                "\n" +
                "Sở dĩ cái điểm này vẫn chưa về nhà, là bởi \u200C vì một giờ trước......\n" +
                "\n" +
                "【 Đinh!】\n" +
                "\n" +
                "【 Lựa chọn hệ thống, khởi động!】\n" +
                "\n" +
                "【 Đêm khuya cô tịch, ngươi dự \u200C định......】\n" +
                "\n" +
                "[ Nghỉ ngơi ] Đều cái điểm này, cũng nên ngủ.( Ban thưởng: Chakra lượng +1)\n" +
                "\n" +
                "[ Thức đêm ] Tối nay không ngủ, thức đêm đọc sách ( Ban thưởng: Trí lực +3)\n" +
                "\n" +
                "[ Thể huấn ] Đoán luyện tới toàn thân đại hãn, lại ngủ tiếp ( Ban thưởng: Thể lực +2)\n" +
                "\n" +
                "[ Kiếm chuyện ] Trong lúc rảnh rỗi, đi trên đường đi dạo hai giờ lại trở về.( Ban thưởng: Huyết kế +100)\n" +
                "\n" +
                "Đúng, chính là thèm ban thưởng.\n" +
                "\n" +
                "Kiếp trước nổ c·hết, trùng sinh trở thành 《 Hokage Nhẫn Giả 》 bên trong Uzumaki Naruto đã có 3 năm, thuận tiện còn đã thức tỉnh hệ thống.\n" +
                "\n" +
                "Hệ thống từ chính mình lúc sinh ra đời liền bắt đầu tăng thêm, cho đến hôm nay mới tăng thêm hoàn tất, thuận tiện còn loại trừ ảnh hưởng túc chủ ngoài ý muốn : Ashura Chakra\n" +
                "\n" +
                "Đúng vậy không tệ, cái hệ thống này đem chính mình nằm ngửa bình thản thông hướng lục đạo cấp cường giả ngoại quải cho gọt không còn!\n" +
                "\n" +
                "Thiếu chút nữa đem Naruto cho tức c·hết.\n" +
                "\n" +
                "Còn tốt, hệ thống lập tức phát lực có tác dụng, chỉ cần hoàn thành tùy ý tuyển hạng, liền có thể thu được tương ứng ban thưởng......\n" +
                "\n" +
                "Hết thảy 4 cái tuyển hạng, cái nào đó tuyển hạng xem xét liền không giống bình thường, phần thưởng phong phú tại chỗ liền vào Naruto mắt.\n" +
                "\n" +
                "Tùy tiện ra đường dạo chơi, Huyết Kế Giới Hạn liền có thể +100 điểm.\n" +
                "\n" +
                "Nên tuyển cái nào hạng đã không cần nói nhiều a?\n" +
                "\n" +
                "Đã ở trong thôn đi dạo một giờ, Naruto suy nghĩ thôn này bên trong phong cảnh coi như không tệ, đêm hôm khuya khoắt chung quanh cũng không người đối với chính mình chỉ trỏ, tránh không kịp.\n" +
                "\n" +
                "Tư tưởng lấy, hắn lại đi qua một con đường.\n" +
                "\n" +
                "Vừa mới chuyển \u200C cái phương hướng, trong tầm mắt liền xông vào một vị mặc áo đen người bịt mặt...... Dưới cánh tay còn giống như kẹp lấy một đứa bé?\n" +
                "\n" +
                "“Ở đâu ra \u200C tiểu quỷ?”\n" +
                "\n" +
                "Người bịt mặt trông thấy \u200C Naruto, ngữ khí bất thiện.\n" +
                "\n" +
                "Không đợi Naruto nói chuyện, hắn liền không nói hai lời một phát Shuriken ném tới, xoay tròn Shuriken tại chỗ đâm vào mi tâm ——\n" +
                "\n" +
                "Bình!\n" +
                "\n" +
                "Thời khắc ngàn cân treo sợi tóc, một cái khác mai Shuriken lao vùn vụt mà tới, hiểm lại càng hiểm mà thay Naruto đỡ được một kích trí mạng này.\n" +
                "\n" +
                "“!!!”\n" +
                "\n" +
                "Naruto cực kỳ hoảng sợ, trong lúc \u200C nhất thời vậy mà không có phản ứng kịp, máu tươi theo cái trán chảy xuống......\n" +
                "\n" +
                "Bá!\n" +
                "\n" +
                "Một thân ảnh chẳng biết lúc nào đã tới, chắn trước mặt Naruto.\n" +
                "\n" +
                "Người bịt mặt giật mình lui lại, không thể tin được: “Làng Lá Ám Bộ? Vì cái gì ngươi sẽ......”\n" +
                "\n" +
                "Không có trả lời, chỉ có nhanh như tật phong hung mãnh thế công.\n" +
                "\n" +
                "“Chờ, chờ!”\n" +
                "\n" +
                "“Trong tay của ta có con tin, ngươi dám ——”\n" +
                "\n" +
                "Tranh!\n" +
                "\n" +
                "Hồ quang thoáng qua, người bịt mặt bị tại chỗ tay cụt.\n" +
                "\n" +
                "Ôm tiểu hài cũng đã rơi vào trong tay Ám Bộ, vừa mới chuẩn bị tiện tay vứt trên mặt đất, lại ngoài ý muốn phát hiện đứa nhỏ này đặc thù......\n" +
                "\n" +
                "Đó là một đôi Byakugan.\n" +
                "\n" +
                "Hyuga nhất tộc!\n" +
                "\n" +
                "Lại cẩn thận kiểm tra một phen: Tiểu nữ hài này đã trúng huyễn thuật, sờ cốt linh cũng liền hơn 3 tuổi, trên trán không có Hyuga Soke no Juinjutsu Lung Trung Điểu Chú Ấn......\n" +
                "\n" +
                "Hyuga Tông gia, mà lại là tộc trưởng Hyuga Hiashi nữ nhi!\n" +
                "\n" +
                "“Huyễn thuật, giải!”\n" +
                "\n" +
                "Bản năng, Ám Bộ giải trừ tiểu nữ hài huyễn thuật.\n" +
                "\n" +
                "Sau đó đem nàng bỏ qua một bên, đồng thời thuận miệng phân phó nàng mang theo Naruto cho ta trốn xa một chút!\n" +
                "\n" +
                "“Bắt cóc Hyuga nhất tộc hậu duệ.” Ám Bộ nhìn xuống tay cụt người bịt mặt, ở trên cao nhìn xuống: “Thậm chí muốn tập kích...... Làng Lá dân.”\n" +
                "\n" +
                "“Hôm nay câu được cá \u200C lớn .”\n" +
                "\n" +
                "Người bịt mặt cảm thấy rất không ổn.\n" +
                "\n" +
                "Vì cái gì, chính mình sẽ đụng tới Làng Lá Ám Bộ? Hơn nữa cái này Ám Bộ thực lực siêu tuyệt, ít nhất có tinh anh Thượng Nhẫn tiêu chuẩn, chẳng lẽ là trong thôn kế hoạch sớm bại lộ?\n" +
                "\n" +
                "Không, không giống!\n" +
                "\n" +
                "Cái này Ám Bộ, giống như là cái kia hoàng mao tiểu quỷ ...... Bảo tiêu?\n" +
                "\n" +
                "Đáng giận, vì cái gì chính mình xui xẻo như vậy?\n" +
                "\n" +
                "Nửa đêm mười một mười hai điểm, tiểu thí hài này tại sao muốn trên đường đi dạo? Con mẹ nó ngươi cho ta về nhà ngủ a!\n" +
                "\n" +
                "Mắt thấy nhiệm vụ thất bại, chính mình giống như cũng muốn biến thành tù binh, người bịt mặt cắn răng một cái, tại chỗ thay đổi Kunai, hướng về lồng ngực của mình mãnh liệt đâm ——\n" +
                "\n" +
                "“bát quái không bích chưởng!”\n" +
                "\n" +
                "Từ đằng xa mà đến cách không một cái tát, đánh bay người bịt mặt Kunai, để cho hắn một cái tay khác cũng đi theo gãy đi qua.\n" +
                "\n" +
                "Cuối con đường, toàn thân áo trắng thân ảnh chớp mắt đã tới.\n" +
                "\n" +
                "Hắn tức giận vô cùng, hai mắt bạo khởi gân xanh, liền muốn một chưởng đem cái kia đáng c·hết người bịt mặt cho đánh gục tại chỗ ——\n" +
                "\n" +
                "Dám buộc nữ nhi của ta, ta muốn ngươi c·hết nha!\n" +
                "\n" +
                "“Hiashi, tỉnh táo một điểm.” \u200C\n" +
                "\n" +
                "Ám Bộ vội vàng ngăn cản, ngăn \u200C hắn lại: “Thôn cần gia hỏa này tình báo.”\n" +
                "\n" +
                "Một câu nói, để cho người đến trong nháy mắt thanh tỉnh không thiếu.\n" +
                "\n" +
                "Gật đầu một cái, một bộ Nhu Quyền điểm huyệt đánh ra, đem người bịt mặt này \u200C huyệt vị phong mấy lần, lại thuận tay vén lên đầu của hắn tráo.\n" +
                "\n" +
                "“Là ngươi ——”\n" +
                "\n" +
                "Trông thấy mặt mũi, Ám \u200C Bộ âm thanh băng lãnh: “Ta tại Làng Mây sứ đoàn gặp qua ngươi!”\n" +
                "\n" +
                "Câu nói này vừa ra \u200C khỏi miệng, Hiashi cũng trong nháy mắt ý thức được cái gì."));



        list.add(new Story("Spy X Family", R.drawable.spy_x_family, "Câu chuyện bắt đầu với điệp viên Twilight, một điệp viên huyền thoại của Westalis, chuyên thực hiện các nhiệm vụ bí mật để giữ gìn hòa bình giữa hai quốc gia Westalis và Ostania. Anh nhận được một nhiệm vụ mới: \"Chiến dịch Strix\", yêu cầu anh tiếp cận một chính trị gia nguy hiểm tên Donovan Desmond. Tuy nhiên, Desmond cực kỳ bí ẩn, chỉ xuất hiện tại các buổi họp phụ huynh của trường Eden Academy – một ngôi trường danh giá dành cho con nhà giàu.\n" +
                "\n" +
                "Để hoàn thành nhiệm vụ, Twilight phải có một gia đình giả, bao gồm một đứa con đủ điều kiện nhập học vào Eden Academy.\n" +
                "\n" +
                "Với danh tính giả là Loid Forger, anh lập tức đến trại trẻ mồ côi để \"nhận con nuôi\" và gặp Anya, một cô bé có vẻ thông minh. Tuy nhiên, anh không biết rằng Anya thực ra là một esp – có khả năng đọc suy nghĩ!\n" +
                "\n" +
                "Anya nhanh chóng nhận ra Loid là điệp viên nhưng giả vờ không biết để được nhận nuôi, vì cô bé rất thích gián điệp. Loid mang Anya về nhà và bắt đầu dạy cô bé cách làm bài kiểm tra để vào Eden Academy.\n" +
                "\n" +
                "Sau nhiều rắc rối hài hước khi chăm sóc Anya, Loid nhận ra làm cha mẹ không hề dễ dàng. Tuy nhiên, vì nhiệm vụ, anh quyết tâm giúp cô bé đậu kỳ thi tuyển sinh của trường.\n" +
                "\n" +
                "Sau khi có con, Loid nhận ra mình cần một người vợ để hoàn thành vỏ bọc gia đình. Cùng lúc đó, một nữ sát thủ chuyên nghiệp Yor Briar cũng đang tìm kiếm một \"người chồng\" để che giấu thân phận sát thủ của mình.\n" +
                "\n" +
                "Yor là một người phụ nữ hiền lành nhưng có kỹ năng giết người đáng sợ. Cô lo lắng rằng nếu không có chồng, cô sẽ bị nghi ngờ là gián điệp hoặc tội phạm. Khi cô nghe nói về Loid – một người đàn ông độc thân có con gái, cô nghĩ rằng đây là cơ hội hoàn hảo để tạo dựng vỏ bọc.\n" +
                "\n" +
                "Loid và Yor tình cờ gặp nhau và ngay lập tức hợp tác vì lợi ích riêng của mỗi người:\n" +
                "Loid cần một người mẹ để hoàn thành gia đình giả.\n" +
                "Yor cần một người chồng để tránh bị nghi ngờ.\n" +
                "\n" +
                "Sau một vài tình huống hài hước, hai người quyết định kết hôn theo kiểu \"hợp đồng\", chính thức tạo ra gia đình Forger: Điệp viên + Sát thủ + Cô bé đọc suy nghĩ.\n" +
                "\n" +
                "Anya vui mừng vì bây giờ cô bé có \"một ông bố gián điệp và một bà mẹ sát thủ\", và cuộc sống của họ bắt đầu với vô số rắc rối nhưng cũng đầy ấm áp!"));



        list.add(new Story("Conan", R.drawable.conan, "Phần lãi gộp trinh thám văn phòng, đối diện bốn tầng tiểu lâu tối tăm phòng nội.\n" +
                "\n" +
                "Đằng Dã đánh giá trước mắt mãn tường báo chí cùng dùng tơ hồng xâu lên tới ảnh chụp, đen như mực đồng tử gian tràn đầy mông lung.\n" +
                "\n" +
                "Hắn xuyên qua, xuyên qua đến thám tử lừng danh Conan thế giới!\n" +
                "\n" +
                "Không chỉ có đi tới Kha Học thế giới, còn trụ tới rồi trong truyền thuyết phạm tội đô thị Beikachou, trở thành một người năm ấy 18 tuổi trinh thám!\n" +
                "\n" +
                "Nhìn đinh ở trên tường báo chí trung “Bình thành niên đại Holmes” đưa tin, Đằng Dã không khỏi mà duỗi tay vuốt ve một chút, theo sau khẽ thở dài một tiếng.\n" +
                "\n" +
                "Nguyên chủ tên là Đằng Dã cùng trị, một năm trước cha mẹ bị người ám sát lặng yên ly thế, không có thân thích không có tiền tiết kiệm hắn vì sinh tồn nhân tiện bắt lấy hung thủ, cao trung thời kỳ liền trở thành toàn chức trinh thám.\n" +
                "\n" +
                "Chỉ là, hắn cái này trinh thám đương đến cũng không thế nào.\n" +
                "\n" +
                "Cùng đi đến nơi nào nơi nào người chết Kudo Shinichi bất đồng, thân là trinh thám hắn cực nhỏ gặp được giết người án, cũng bởi vậy lăn lộn một năm cũng không có hỗn ra cái gì thanh danh.\n" +
                "\n" +
                "Ngày thường duy nhất thu vào cũng cũng chỉ có tiếp thu trảo miêu trảo cẩu hằng ngày ủy thác, thậm chí mỗi một lần cố chủ đều sẽ xa hơn thấp hơn thị trường giới giá cả tới ủy thác hắn, hắn cũng không hảo cự tuyệt, bởi vì đây là hắn toàn bộ sinh hoạt nơi phát ra.\n" +
                "\n" +
                "Cứ như vậy, đi sớm về trễ, ở trở thành trinh thám một năm thời gian, không phải ở tìm miêu chính là ở trảo cẩu trên đường hắn rốt cuộc không chịu nổi.\n" +
                "\n" +
                "Vốn là tâm thần và thể xác đều mệt mỏi thân thể ở ngày hôm qua điều tra cùng nhau ngoại tình sự kiện thời điểm ngoài ý muốn nhiễm phong hàn, ở sốt cao hơn bốn mươi độ dưới tình huống, với gió lạnh gào thét ban đêm chết đột ngột rời đi nhân thế.\n" +
                "\n" +
                "“Thật là bi thôi……”\n" +
                "\n" +
                "Đằng Dã thở dài một tiếng, đối với nguyên chủ bi kịch, cũng rất là đồng tình.\n" +
                "\n" +
                "Từ hắn kế thừa ký ức tới xem, nguyên chủ kỳ thật cũng không cần quá đến như vậy mệt, liền tính là đi ra ngoài thuê nhà lấy hắn chăm chỉ tinh thần, sinh hoạt lên đều dư dả.\n" +
                "\n" +
                "Đáng tiếc hắn không bỏ xuống được, không bỏ xuống được từ đóng cửa cha mẹ công ty nơi đó kế thừa lại đây duy nhất một đống bốn tầng tiểu lâu……\n" +
                "\n" +
                "Phải biết rằng, nghê hồng nơi này chính là còn có cố định bất động sản thuế, lấy Đằng Dã trước mắt bốn tầng lâu tới nói, một năm liền phải thu 150 vạn yên Nhật cố định bất động sản thuế, lấy ngay lúc đó tỷ giá hối đoái tính lên tương đương với ngay lúc đó mười lăm vạn cny!\n" +
                "\n" +
                "Ở nghê hồng đừng động ngươi có phải hay không người trưởng thành, chỉ cần phòng ở ở ngươi danh nghĩa, ngươi phải nộp thuế!\n" +
                "\n" +
                "Nguyên chủ một đơn ủy thác nhiều lời cũng chỉ có thể kiếm năm vạn yên Nhật, có đôi khi thậm chí cũng chỉ có không đến hai vạn yên Nhật.\n" +
                "\n" +
                "Bào đi bình thường sinh hoạt phí tổn, quanh năm suốt tháng, nguyên chủ muốn bổ thượng 150 vạn thuế khoản, chính mình còn lưu không dưới một chút tiền tiết kiệm.\n" +
                "\n" +
                "Nghê hồng này thuế vụ, thật tàn nhẫn, liền hắn cái này 18 tuổi đáng thương bất lực hài tử đều không buông tha.\n" +
                "\n" +
                "Đến nỗi cho thuê, hắn cũng không phải không có nghĩ tới…… Nhưng hắn mới 18 tuổi, ở không có người giám hộ dưới tình huống không thể cho thuê phòng ốc.\n" +
                "\n" +
                "Leng keng!\n" +
                "\n" +
                "Lúc này, chuông cửa tiếng vang lên.\n" +
                "\n" +
                "Đằng Dã nghe vậy trong lòng căng thẳng……\n" +
                "\n" +
                "Không phải là lại đây thu bất động sản phí đi?\n" +
                "\n" +
                "Hắn hiện tại đỉnh đầu thượng đã có thể dư lại hơn một trăm vạn, này nếu là thu đi rồi, phỏng chừng năm nay cố định bất động sản thuế liền giao không nổi!\n" +
                "\n" +
                "Thở dài, hắn chỉ phải lược quá một trăm mét vuông phòng ngủ, đi vào trước cửa, đẩy ra cửa phòng.\n" +
                "\n" +
                "Ánh vào mi mắt, không phải thân xuyên tây trang trên mặt treo đáng ghê tởm biểu tình vật quản, mà là một vị thân xuyên màu xanh biển giáo phục trên đầu trường sừng nữ hài.\n" +
                "\n" +
                "Cửa phòng đẩy ra sau, Mori Ran nhìn nửa che cửa nội gầy yếu thả cẩn thận thiếu niên, lộ ra nhàn nhạt mỉm cười, còn lễ phép tính mà cúc một cung: “Đằng Dã tiền bối ngài hảo, ta kêu Mori Ran, liền ở tại tiền bối gia đối diện, cùng tiền bối cùng lớp…… Đột nhiên mạo muội quấy rầy phi thường xin lỗi, nhưng ngài đã một tháng không có tới trường học, điện thoại cũng đánh không thông, cho nên lão sư cũng chỉ có thể an bài ta lại đây xác nhận tình huống……”\n" +
                "\n" +
                "Cùng lớp, tiền bối, Mori Ran?\n" +
                "\n" +
                "Đúng rồi, nguyên chủ nơi cao trung giống như chính là đế đan cao trung tới…… Bởi vì nửa đường chạy tới đương toàn chức trinh thám, nguyên chủ thành tích bởi vậy xuống dốc không phanh, cuối cùng chỉ có thể bị trường học giáng cấp xử lý…… Cho nên hiện tại hắn cùng Mori Ran hẳn là cùng lớp.\n" +
                "\n" +
                "Cũng bởi vậy, vốn dĩ liền đối trường học không ôm có hy vọng nguyên chủ càng thêm bãi lạn, vì kiếm tiền, một tháng đều sẽ không đi trường học một chuyến……\n" +
                "\n" +
                "“A…… Thật là xin lỗi, này một tháng ta vẫn luôn đều ở tiếp đủ loại ủy thác, thật sự là không thể phân thân.”\n" +
                "\n" +
                "Đằng Dã ngượng ngùng mà gãi gãi cái ót.\n" +
                "\n" +
                "Đối với Mori Ran, hắn ấn tượng đầu tiên vẫn là không tồi.\n" +
                "\n" +
                "Rất có lễ phép nữ hài, cười đến thực ngọt, thực ôn nhu, thậm chí còn đối hắn sử dụng kính ngữ.\n" +
                "\n" +
                "“Đằng Dã tiền bối là cao trung sinh trinh thám sao?”\n" +
                "\n" +
                "Nghe được ủy thác một từ, Tiểu Lan kinh ngạc một câu.\n" +
                "\n" +
                "“Phải nói là toàn chức trinh thám……”\n" +
                "\n" +
                "Đằng Dã lộ ra một mạt cười khổ, “Rốt cuộc ta sinh hoạt nơi phát ra liền ở chỗ này.”\n" +
                "\n" +
                "“Nguyên lai là như thế này.”\n" +
                "\n" +
                "Tiểu Lan đánh giá Đằng Dã, tái nhợt mặt, gầy yếu thân hình, dinh dưỡng bất lương bộ dáng.\n" +
                "\n" +
                "Xuyên thấu qua hờ khép kẹt cửa, mơ hồ còn có thể nhìn đến phòng nội chồng chất đầy đất mì gói chén.\n" +
                "\n" +
                "Tức khắc, nàng giống như minh bạch cái gì.\n" +
                "\n" +
                "“Nhà của chúng ta mới vừa làm tốt cơm, không biết Đằng Dã tiền bối……”\n" +
                "\n" +
                "“Nếu phần lãi gộp đồng học lời nói đã đưa tới, ta đây liền không nhiều lắm để lại, ta cũng rất vội…… Nếu có rảnh ta sẽ đi trường học……”\n" +
                "\n" +
                "Không đợi nàng nói cho hết lời, Đằng Dã liền lễ phép tính mà trở về một câu, nói xong, liền đóng cửa lại.\n" +
                "\n" +
                "“Ai?”\n" +
                "\n" +
                "Mori Ran trên mặt ôn nhu tươi cười dần dần cứng đờ, hòa hoãn một phen sau thở dài.\n" +
                "\n" +
                "Mất đi cha mẹ Đằng Dã tiền bối nhất định quá thật sự khó khăn đi, bằng không cũng sẽ không không đi học cũng muốn tiếp thu ủy thác kiếm tiền.\n" +
                "\n" +
                "Hôm nay buổi tối tiền bối chỉ sợ cũng muốn ăn cái loại này không có dinh dưỡng đồ vật.\n" +
                "\n" +
                "Thật là, rõ ràng đều gầy đến da bọc xương!\n" +
                "\n" +
                "Hôm nào nhất định phải thỉnh tiền bối ăn một đốn tốt!\n" +
                "\n" +
                "Lắc lắc đầu, Tiểu Lan trong lòng có chút tiếc nuối.\n" +
                "\n" +
                "Đóng cửa lại, Đằng Dã yên lặng đi vào ban công trước, nhìn chính đi trở về gia Tiểu Lan, không khỏi mà thở dài một tiếng.\n" +
                "\n" +
                "Nói đến cùng Tiểu Lan chỉ là ở tại hắn đối diện người xa lạ thôi, tâm ý hắn lãnh.\n" +
                "\n" +
                "Nhưng cho dù là xuyên qua, thay đổi một cái linh hồn, thế giới này nguyên chủ yêu cầu tiền khốn quẫn cũng như cũ vô pháp thoát khỏi.\n" +
                "\n" +
                "Tóm lại, đi học là không có khả năng, thà rằng ở bên ngoài mệt chết, hắn Đằng Dã đời này đều không thể lại bước vào vườn trường một bước!\n" +
                "\n" +
                "“Đinh! Kiểm tra đo lường đến hệ thống nhiệm vụ!”\n" +
                "\n" +
                "【 thỉnh ký chủ giữ lại trụ học sinh thân phận, tránh cho bị khai trừ! Hoàn thành nhiệm vụ khen thưởng trinh thám chức nghiệp trói định, tiền mặt mười vạn yên Nhật! 】\n" +
                "\n" +
                "Đây là hệ thống?\n" +
                "\n" +
                "Đằng Dã nhìn bên tai truyền đến thanh âm, trước mắt nhảy ra hệ thống quầng sáng, không khỏi mà ngây người một chút.\n" +
                "\n" +
                "Một lát sau, hắn liền tiếp nhận rồi hệ thống giả thiết, dù sao cũng là người xuyên việt, không có hệ thống mới xem như việc lạ.\n" +
                "\n" +
                "Bất quá nói trở về, này hệ thống khen thưởng, chân thật ở!\n" +
                "\n" +
                "Mười vạn yên Nhật, đuổi kịp hắn hai đơn kếch xù ủy thác thù lao, vốn dĩ hắn còn tính toán tiếp tục bãi lạn thẳng đến bị thôi học mới thôi, nhưng không nghĩ tới này hệ thống liền nhảy ra tới, còn muốn thưởng cho hắn mười vạn yên Nhật!\n" +
                "\n" +
                "Chỉ có thể nói, hắn cấp đến thật sự là quá nhiều!\n" +
                "\n" +
                "Đi học, cần thiết đi học, hôm nay liền tính là Jesus tới đều lưu không được!"));






        list.add(new Story("Doraemon", R.drawable.doraemon, "Nhật Bản, Đông Kinh, luyện mã khu.\n" +
                "\n" +
                "“Đệ đệ, nên rời giường, lại không dậy nổi trên giường học liền phải đến muộn, ngươi cũng không nghĩ mới vừa chuyển trường ngày đầu tiên liền đến trễ đi!” Thanh mộc thiên diễn nhẹ nhàng đẩy còn nằm ở trên giường một ngủ không dậy nổi thanh mộc sầm phong.\n" +
                "\n" +
                "“Lão ca, lại làm ta ngủ năm phút, liền năm phút.” Sầm phong từ ổ chăn trung vươn năm cái ngón tay.\n" +
                "\n" +
                "“Ai, hành đi!” Chính mình đệ đệ thanh mộc thiên diễn đành phải sủng, dù sao chỉ là ngủ nướng năm phút mà thôi, ở hắn xem ra này không đáng kể chút nào.\n" +
                "\n" +
                "Thanh mộc thiên diễn vừa mới rời đi phòng, sầm phong liền từ trên giường bò lên, bị đánh thức hắn giờ phút này đã không hề buồn ngủ.\n" +
                "\n" +
                "Bỏ đi trên người áo ngủ, thay sạch sẽ quần áo, từ trên giường đi xuống, chuẩn bị đi vào rửa mặt gian đánh răng rửa mặt sầm phong đột nhiên nghe được chính mình trong óc nội truyền đến một đạo lược hiện đáng yêu thanh âm.\n" +
                "\n" +
                "【 tích, phát hiện ký chủ thanh mộc sầm phong, đang ở xác nhận này thân phận……】\n" +
                "\n" +
                "【 tích, xác nhận thành công, vạn giới đánh dấu hệ thống đang ở trói định……】\n" +
                "\n" +
                "【 tích, trói định thành công……】\n" +
                "\n" +
                "Sầm phong: “Là ta rời giường phương thức không đối vẫn là ta căn bản không có tỉnh ngủ? Nếu không lại đi nằm một hồi?”\n" +
                "\n" +
                "【 ký chủ, ngươi làm sao vậy? Vì cái gì đãi tại chỗ một chút phản ứng đều không có? 】\n" +
                "\n" +
                "ok! Lúc này xác định, căn bản không phải ảo giác!\n" +
                "\n" +
                "“Ngươi vừa mới nói, ngươi là hệ thống? Còn cái gì xác nhận thân phận, chẳng lẽ ta trọng sinh cùng ngươi có quan hệ?” Lấy lại tinh thần sầm phong trực tiếp hỏi ra trong lòng nghi hoặc.\n" +
                "\n" +
                "Kiếp trước sầm phong ở tao ngộ tai nạn xe cộ ngoài ý muốn tử vong sau, hắn phát hiện chính mình cũng không có bởi vậy chết đi, mà là trọng sinh tới rồi Nhật Bản trở thành một người mới sinh ra trẻ con.\n" +
                "\n" +
                "Kiếp trước vốn là cô nhi hắn cũng bởi vì lúc này đây trọng sinh mà có được người nhà.\n" +
                "\n" +
                "Sầm phong này một đời tên cùng kiếp trước không có bất luận cái gì khác biệt, trừ bỏ phía trước nhiều một cái thanh mộc dòng họ này ngoại.\n" +
                "\n" +
                "Năm nay sầm phong đã chín tuổi, tại đây chín năm hắn cũng phát hiện chính mình là xuyên qua đến một cái niên đại tương đối sớm song song thế giới.\n" +
                "\n" +
                "Ở phía trước chín năm trung hắn còn không rõ vì cái gì chính mình sẽ xuyên qua trọng sinh, thẳng đến hôm nay mạc danh đạt được cái này tự xưng vì vạn giới đánh dấu hệ thống sau, hắn mới hoàn toàn minh bạch.\n" +
                "\n" +
                "【 đúng vậy, ký chủ, thật là ta đem ngươi đưa tới thế giới này, kỳ thật ở quá khứ chín năm trung ta đều vẫn luôn đãi ở ngươi trong đầu, ngươi chỉ là không có nhận thấy được thôi. 】\n" +
                "\n" +
                "“Quả nhiên là như thế này a!” Đã đoán được điểm này sầm phong vốn không có cỡ nào kinh ngạc, nhưng hệ thống tiếp theo câu nói lại làm hắn sững sờ ở tại chỗ.\n" +
                "\n" +
                "【 ký chủ, nhân tiện nói cho ngươi một câu, nơi này là Doraemon thế giới! 】\n" +
                "\n" +
                "Sầm phong: “……” Phong quá lớn, có điểm không nghe thấy, nếu không, ngươi lặp lại lần nữa.\n" +
                "\n" +
                "Thấy chính mình ký chủ không có phản ứng, hệ thống đành phải lại lặp lại một lần.\n" +
                "\n" +
                "Lại một lần đạt được xác nhận sầm phong nghĩ nghĩ cảm thấy ở Doraemon thế giới cũng không có gì không tốt, rốt cuộc thế giới này cũng không có gì nguy hiểm không phải sao?\n" +
                "\n" +
                "【 đúng rồi, ký chủ, ngươi phải tiến hành hôm nay đánh dấu sao? 】\n" +
                "\n" +
                "Đánh dấu?\n" +
                "\n" +
                "A, đúng rồi, sầm phong nhớ tới chính mình này mới vừa trói định hệ thống giống như gọi là vạn giới đánh dấu hệ thống, nói cách khác hắn có thể thông qua đánh dấu tới đạt được khen thưởng.\n" +
                "\n" +
                "“Đánh dấu đi!” Sầm phong không sao cả xua xua tay, liền tiếp tục đi vào rửa mặt đài tiến hành rửa mặt.\n" +
                "\n" +
                "Đương hắn rửa mặt đến một nửa khi, hệ thống thanh âm lại lần nữa truyền đến.\n" +
                "\n" +
                "【 đánh dấu thành công, chúc mừng ký chủ đạt được khen thưởng: Toàn nguyên tố thần chi mắt! 】\n" +
                "\n" +
                "Sầm phong “Phốc” một ngụm đem trong miệng nước trong phun ra.\n" +
                "\n" +
                "Cái gì ngoạn ý? Thần chi mắt? Vẫn là? Toàn nguyên tố thần chi mắt.\n" +
                "\n" +
                "Đột nhiên một đạo kim quang hiện lên, một quả màu cam mang theo nham thạch đánh dấu li nguyệt kiểu dáng thần chi mắt xuất hiện ở hắn trước mặt.\n" +
                "\n" +
                "Sầm phong đem bàn chải đánh răng cùng rửa mặt ly buông, bắt lấy trước mặt thần chi mắt, ngay sau đó một đạo chỉ có hắn mới có thể thấy quang bình xuất hiện ở hắn trước mặt.\n" +
                "\n" +
                "【 toàn nguyên tố thần chi mắt ( li nguyệt khoản ): Ẩn chứa phong, nham, lôi, thảo, thủy, hỏa, băng bảy loại bất đồng nguyên tố thần chi mắt, có được nó người có thể sử dụng này bất đồng bảy loại nguyên tố lực.\n" +
                "\n" +
                "( chú: Ở sử dụng bất đồng nguyên tố khi, thần chi mắt bề ngoài cùng thuộc tính sẽ tự động phát sinh chuyển biến. ) 】\n" +
                "\n" +
                "“Thật là thần chi mắt!” Đối với này ngoạn ý sầm phong chính là phi thường quen thuộc, rốt cuộc đây chính là cùng hắn kiếp trước chơi qua một trò chơi có quan hệ.\n" +
                "\n" +
                "Sầm phong cũng không do dự, hắn đem hiện tại tạm thời vì nham hệ thuộc tính thần chi mắt treo ở bên hông, ngược lại rửa mặt liền xuống lầu ăn cơm."));




        list.add(new Story("Thôn Thiên Long Vương", R.drawable.thonthienlongvuong, "\"Sở Giang Hà, ta muốn giết ngươi!\"\n" +
                "\n" +
                "Thiếu niên từ ác mộng bên trong bừng tỉnh, cái kia nguyên bản khá là thanh tú trên mặt, giờ phút này lại là dữ tợn vô cùng, sát ý trùng thiên!\n" +
                "\n" +
                "Hắn tên là Lý Trường Không, Chân Võ Môn Ngoại Môn Đệ Nhất Thiên Tài Đệ Tử, Chân Võ Môn chính là Chiến Thần Đại Lục Nam Vực Thập Đại Tông Môn một trong, thân làm Chân Võ Môn Ngoại Môn thủ đồ, hắn tương lai tiền đồ, vô khả hạn lượng.\n" +
                "\n" +
                "Nhưng là, ở Tông Môn tổ chức Huyết Sắc Thí Luyện bên trong, hắn bị bản thân càng tín nhiệm huynh đệ Sở Giang Hà hãm hại, đẩy vào Tông Môn Tuyệt Địa Huyết Hồn Cốc bên trong.\n" +
                "\n" +
                "Hắn cửu tử nhất sinh, từ Huyết Hồn Cốc bên trong đi ra, lại mất đi một thân tu vi, trở thành Phế Nhân.\n" +
                "\n" +
                "Đi ra sau đó, hắn vốn định hướng Tông Môn cáo trạng Sở Giang Hà, không ngờ Sở Giang Hà lại là Ác Nhân cáo trạng trước, dẫn đầu hướng Tông Môn cáo trạng Lý Trường Không, nói Lý Trường Không ý đồ hãm hại hắn, kết quả bị hắn phát giác, cuối cùng tranh chấp phía dưới, Lý Trường Không mới là ngã vào Huyết Hồn Cốc bên trong.\n" +
                "\n" +
                "Bởi vì hắn đã thành Phế Nhân, mà Sở Giang Hà tư chất trác tuyệt, gần thứ với hắn phía dưới, Tông Môn làm sao có thể vì một cái Phế Nhân, mà đi giáng tội với một cái Thiên Tài Đệ Tử, cuối cùng, hắn bị khu trục ra Chân Võ Môn, đồng thời tuyên bố vĩnh không thu nhận.\n" +
                "\n" +
                "Đó là hắn, còn tâm tồn huyễn tưởng, quỳ ở Tông Môn bên ngoài, trọn vẹn ba ngày ba đêm, hắn không nhúc nhích tí nào, như là Thạch Điêu một dạng.\n" +
                "\n" +
                "Nhưng là kết quả, không có người để ý tới hắn, những cái kia đã từng đối với hắn a dua nịnh hót đồng môn sư huynh đệ, nguyên một đám nóng trào trào phúng, những cái kia đã từng đối với hắn đủ kiểu quan tâm Tông Môn Trưởng Lão, nguyên một đám liền con mắt đều lười đi nhìn hắn một cái.\n" +
                "\n" +
                "Đã từng Vô Thượng Thiên Tài, lại là luân làm một cái trò cười, ở Tông Môn bên trong điên cuồng truyền bá, trở thành vô số người trà dư tửu hậu trò cười.\n" +
                "\n" +
                "Nếu không phải hắn Sư Tôn Thương Vân Trưởng Lão thẹn trong lòng, sai người đem hắn mang về Gia Tộc bên trong, chỉ sợ giờ phút này Lý Trường Không, sớm cũng đã chết xa xứ tha hương, hóa thành một sợi vong hồn.\n" +
                "\n" +
                "\"Sở Giang Hà!\"\n" +
                "\n" +
                "Lý Trường Không ngẩng đầu lên, một ngụm thiết nha cơ hồ cắn bể, cái kia khắc cốt hận ý, tràn ngập tại hắn lồng ngực bên trong.\n" +
                "\n" +
                "\"Ta đem ngươi coi huynh đệ, ngày thường chưa từng bạc đãi với ngươi, chính là chiếm được Công Pháp, đều vô tư cùng ngươi chia sẻ, không nghĩ ngươi vậy mà sẽ tại ta phía sau, cho ta trí mạng một kích!\"\n" +
                "\n" +
                "\"Thù này không báo, ta Lý Trường Không, liền uổng làm người!\"\n" +
                "\n" +
                "Lý Trường Không trong lòng, âm thầm phát thệ!\n" +
                "\n" +
                "\"Thiếu Gia, ngươi rốt cục tỉnh?\"\n" +
                "\n" +
                "Hắn mới vừa vặn đứng dậy, đột nhiên bên tai truyền đến một đạo quen thuộc thanh âm, nhường hắn liền là nhìn tới.\n" +
                "\n" +
                "Một trương tú lệ động nhân nhưng lại mang theo ngây thơ khuôn mặt, xuất hiện ở hắn trước mặt, hai tay dâng chén thuốc, chén thuốc bên trên vẫn truyền đến nồng hậu dày đặc gay mũi mùi thuốc, thiếu nữ trên mặt lại là mang theo một tia kinh hỉ biểu lộ.\n" +
                "\n" +
                "\"Liên Nhi.\"\n" +
                "\n" +
                "Lý Trường Không trong lòng khẽ động, nhẹ giọng kêu lên một cái.\n" +
                "\n" +
                "Hắn xuất thân, cũng không như thế nào hiển hách, bất quá là vùng đất xa xôi Lý gia chi thứ Đệ Tử, phụ mẫu đều mất, chỉ có cái này nha hoàn Liên Nhi, làm bạn hắn cùng một chỗ lớn lên.\n" +
                "\n" +
                "Bất quá đến tuổi thời điểm, Sư Tôn Thương Vân Trưởng Lão đi ngang qua nơi đây, gặp hắn tư chất xuất chúng, liền đem hắn dẫn tới Chân Võ Môn. Từ đó về sau, hắn liền bắt đầu triển lộ vô song tư chất, bất quá là mấy năm thời gian, chính là trở thành Chân Võ Môn Ngoại Môn Đệ Nhất Đệ Tử.\n" +
                "\n" +
                "Chỉ đáng tiếc, tất cả những thứ này, đều bị Sở Giang Hà làm hỏng . . .\n" +
                "\n" +
                "\"Thiếu Gia, ngươi hù chết Liên Nhi, Liên Nhi còn coi là . . .\"\n" +
                "\n" +
                "Thiếu nữ gặp hắn vô sự, trong lòng trấn an, chỉ là nhớ tới lúc trước kinh hãi, không khỏi hai mắt phiếm hồng.\n" +
                "\n" +
                "Nhìn thấy thiếu nữ lộ ra chân tình, Lý Trường Không trong lòng hổ thẹn, hắn tiến vào Chân Võ Môn sau đó, cơ hồ không thế nào trở lại qua, ấn tượng bên trong, chỉ có chút ít hai ba lần mà thôi.\n" +
                "\n" +
                "Đối cái này nha hoàn, hắn đều gần như sắp muốn quên đi, chưa từng nghĩ, khi hắn tu vi bị phế sau đó, cái này nha hoàn lại vẫn là ở tại chỗ chờ đợi, yên lặng chiếu cố hắn cái này Thiếu Gia.\n" +
                "\n" +
                "\"Thiếu Gia, ngươi không có gì đáng ngại a? Đến, đem những cái này dược uống, ngươi liền sẽ tốt.\" Thiếu nữ đưa tới trong tay chén thuốc, muốn cho hắn ăn uống xong.\n" +
                "\n" +
                "Bất quá Lý Trường Không lại là khoát khoát tay, nói khẽ: \"Liên Nhi, ta không có gì đáng ngại, không cần uống dược.\"\n" +
                "\n" +
                "Hắn lúc trước sở dĩ hôn mê, chỉ là bởi vì liên tục gặp đả kích, lại tăng thêm tu vi bị phế, thân thể suy yếu, tàu xe mệt nhọc phía dưới, nộ khí công tâm, mới là ngất đi.\n" +
                "\n" +
                "Bây giờ tất nhiên tỉnh lại, thân thể tất nhiên là không có cái gì trở ngại, về phần tu vi bị phế, cũng không phải chỉ là một bát dược có thể chữa cho tốt.\n" +
                "\n" +
                "\"Ta lần này tu vi bị phế, ngược lại cũng không phải không có chỗ tốt, để cho ta có thể thấy rõ cái thế giới này. Ngày xưa, ta làm Chân Võ Môn Ngoại Môn Đệ Nhất Thiên Tài lúc, bằng hữu khắp thiên hạ, đủ loại nịnh nọt, phong quang vô hạn, bây giờ nhìn đến, trong đó lại có mấy cái thực tình đối đãi ta người?\"\n" +
                "\n" +
                "Lý Trường Không tự giễu cười một tiếng, hắn nghèo túng đến nay, chỉ sợ cũng liền chỉ có nha hoàn Liên Nhi, còn có thể phụng dưỡng hắn tả hữu mà thôi.\n" +
                "\n" +
                "\"Cái thế giới này, chung quy là cường giả vi tôn, luôn có một ngày, ta muốn tự tay đoạt lại vinh quang, đem những cái này mắt chó coi thường người gia hỏa, hết thảy một cước giết chết, mới giải ta mối hận trong lòng!\"\n" +
                "\n" +
                "Lý Trường Không chăm chú mà nắm chặt nắm đấm, thần sắc kiên định, ánh mắt nhìn phía xa xôi Chân Võ Môn vị trí phương hướng.\n" +
                "\n" +
                "Liên Nhi gặp Lý Trường Không lâm vào trầm tư, liền nhẹ nhàng buông xuống chén thuốc, không làm kinh động Lý Trường Không, trực tiếp đi ra ngoài.\n" +
                "\n" +
                "Kẽo kẹt một tiếng, đại môn đóng lại, chỉ lưu lại Lý Trường Không một người trong phòng.\n" +
                "\n" +
                "\"Bây giờ, trọng yếu nhất, chính là khôi phục tu vi, chỉ có nắm giữ cường đại thực lực, lại có thể đủ nặng về Đỉnh Phong!\"\n" +
                "\n" +
                "Lý Trường Không tiến vào Chân Võ Môn, đã có sáu năm thời gian, cái này sáu năm thời gian, hắn tu vi cũng đã không thể coi thường, trở thành Thần Phủ cường giả.\n" +
                "\n" +
                "Bất quá bây giờ, hắn tu vi bị phế, sáu năm khổ tu, hóa thành công dã tràng.\n" +
                "\n" +
                "Chỉ là hắn chung quy là kiên định người, kinh lịch sau khi đả kích, một khỏa Đạo Tâm càng là cứng cỏi vô cùng, như thép như sắt, vô luận cái dạng gì đả kích, đều có thể thừa nhận được.\n" +
                "\n" +
                "Lập tức, Lý Trường Không chính là vận chuyển Chân Võ Luyện Thể Quyết, đây là Chân Võ Môn Vô Thượng Công Pháp, nếu là lúc trước, chỉ cần hắn hơi vừa vận chuyển Chân Võ Luyện Thể Quyết, thể nội Linh Lực sinh sôi không ngừng, có thể cho hắn nắm giữ cường đại chiến lực.\n" +
                "\n" +
                "Nhưng là bây giờ, hắn mới vừa mới vận chuyển Chân Võ Luyện Thể Quyết, lập tức chính là cảm nhận được một cỗ toàn tâm đau đớn, loại kia kịch liệt đau đớn, như hàng vạn con kiến Phệ Tâm đồng dạng, nhường Lý Trường Không mồ hôi lạnh đầm đìa.\n" +
                "\n" +
                "\"Quả nhiên vẫn là dạng này a, mỗi một lần vận chuyển Chân Võ Luyện Thể Quyết, cũng như hàng vạn con kiến Phệ Tâm đồng dạng, căn bản không cách nào ngưng tụ Linh Lực!\"\n" +
                "\n" +
                "Lý Trường Không thở dài một tiếng, hắn thể nội Đan Điền, sớm cũng đã bể nát, hắn đã từng nội thị Đan Điền, nguyên bản Linh Lực bành trướng Đan Điền, cũng đã biến thành huyết hồng một mảnh, tựa hồ là Hỗn Độn đồng dạng trạng thái.\n" +
                "\n" +
                "Chân Võ Môn mấy vị tu vi cao thâm Trưởng Lão, thậm chí Tông Chủ đều tự mình xuất thủ, điều tra hắn thể nội tình hình, nhưng nguyên một đám đều là lắc đầu không ngừng, tại hắn trong Đan Điền, không có cảm nhận được mảy may Linh Khí ba động.\n" +
                "\n" +
                "\"Đan Điền phá toái, cả đời này, cũng không cách nào ở Võ Đạo có mảy may thành tựu.\"\n" +
                "\n" +
                "Tông Chủ Tiêu Huyền một câu, càng là cơ hồ phán quyết hắn chết hình, nhường hắn từ được chú mục Đệ Nhất Thiên Tài, ngã xuống thần đàn, trở thành vô số người cười nhạo đối tượng.\n" +
                "\n" +
                "\"Không, ta không thể từ bỏ!\"\n" +
                "\n" +
                "\"Từ bỏ, liền mang ý nghĩa ta đây bối phận, chỉ có thể làm một cái Phế Nhân!\"\n" +
                "\n" +
                "\"Sở Giang Hà, còn có những cái kia lúc trước vứt bỏ ta người, hiện tại đều còn sống được hảo hảo, ta muốn một lần nữa bước lên Chân Võ Môn, đem những cái này dối trá gia hỏa, hết thảy giẫm ở dưới chân, một cước nghiền chết!\"\n" +
                "\n" +
                "\"Ta muốn trùng tu Võ Đạo, trở thành cường giả, cầm lại thuộc về ta vinh quang!\"\n" +
                "\n" +
                "Ròng rã mấy cái canh giờ, Lý Trường Không không ngừng vận chuyển Chân Võ Luyện Thể Quyết, cái kia kịch liệt đau đớn không ngừng truyền đến, nhưng là hắn lại là đau khổ cắn răng kiên trì, thủy chung không chịu từ bỏ.\n" +
                "\n" +
                "Hắn một thân quần áo, sớm đã bị mồ hôi lạnh thẩm thấu, như bị nước xối qua một dạng.\n" +
                "\n" +
                "\"Lại đến!\"\n" +
                "\n" +
                "Lý Trường Không cắn chặt hàm răng, lần thứ hai vận chuyển Chân Võ Luyện Thể Quyết.\n" +
                "\n" +
                "Xuy xuy xuy . . .\n" +
                "\n" +
                "Đúng lúc này, hắn thể nội, đúng là truyền đến từng đạo từng đạo tiếng vang, ẩn ẩn có Huyết Quang lộ ra.\n" +
                "\n" +
                "\"Đây là có chuyện gì?\"\n" +
                "\n" +
                "Lý Trường Không khiếp sợ không thôi, hắn liền là triệu tập ít ỏi Tinh Thần Lực, chìm vào Đan Điền, tinh tế xem xét lên.\n" +
                "\n" +
                "Cái này xem xét, hắn trong lòng chấn kinh càng diễn ra càng mãng liệt, chỉ thấy nguyên bản một mảnh huyết hồng Đan Điền, bây giờ lại có một mai Huyết Châu hiện ra đến, cái kia Huyết Châu phía trên, hình như có Chân Long đằng phi, yêu dị vô cùng.\n" +
                "\n" +
                "Soạt!\n" +
                "\n" +
                "Sau một khắc, hắn ý niệm lại chính là một trong nặng, không biết đến từ đâu một cỗ lực kéo, đem hắn ý niệm kéo vào một chỗ thần bí không gian bên trong.\n" +
                "\n" +
                "Lý Trường Không mờ mịt mà đánh giá bốn phía, chỉ thấy bốn phía tối tăm mờ mịt một mảnh, rộng lớn vô biên.\n" +
                "\n" +
                "\n" +
                "\"Đây là chỗ nào?\"\n" +
                "\n" +
                "Lý Trường Không có chút mộng, hắn tinh tế hồi tưởng, đột nhiên con mắt sáng lên, trong Đan Điền viên kia Huyết Châu, hắn không phải là không có gặp qua.\n" +
                "\n" +
                "Tại Chân Võ Môn Huyết Sắc Thí Luyện bên trong, hắn bị Sở Giang Hà đẩy vào Huyết Hồn Cốc bên trong, liền là lại Huyết Hồn Cốc, hắn xa xa thấy được một khỏa Huyết Châu trùng thiên mà lên, sau đó hắn chính là hôn mê, chờ hắn tỉnh lại, liền đã phát hiện bản thân Đan Điền phá toái, mất hết tu vi.\n" +
                "\n" +
                "\"Chẳng lẽ ta trong Đan Điền viên kia Huyết Châu, liền là lại Huyết Hồn Cốc trông được đến Huyết Châu, cũng là bởi vì giờ khắc này Huyết Châu, ta mới có thể mất hết tu vi?\"\n" +
                "\n" +
                "Lý Trường Không thầm nghĩ trong lòng, ngoại trừ nguyên nhân này ra, hắn thật sự là tìm không thấy cái khác giải thích.\n" +
                "\n" +
                "\"Thôn Thiên Huyết Châu kích hoạt, Thôn Thiên Long Mạch thức tỉnh, có thể bắt đầu tu luyện Thôn Thiên Long Đế Quyết!\"\n" +
                "\n" +
                "Đúng lúc này, một đoạn cổ lão Huyền Ảo văn tự, trực tiếp tại Lý Trường Không trong đầu sinh ra, một cái kia cổ lão Huyền Ảo văn tự, mỗi một cái đều hàm chứa vô cùng Huyền Ảo, thâm thuý tối nghĩa, rất khó lý giải.\n" +
                "\n" +
                "Lý Trường Không chỉ cảm thấy bản thân nho nhỏ đầu, cơ hồ bị nhồi vào, trong óc, lưu manh nặng nề.\n" +
                "\n" +
                "Thật lâu, hắn rốt cục mở ra hai mắt, trong mắt có không cách nào lúc này vẻ mừng như điên.\n" +
                "\n" +
                "Thôn Thiên Long Đế Quyết, là truyền thừa từ Long Thần nhất mạch cường đại Công Pháp, chỉ có nắm giữ Thôn Thiên Huyết Mạch người, lại có thể đủ tu luyện, tu luyện đến Đỉnh Phong, có thể Thôn Nhật Nguyệt Tinh Thần, thành tựu Long Thần Bất Diệt Thể, Bất Tử Bất Diệt!\n" +
                "\n" +
                "\"Đại nạn không chết, tất có hậu phúc, Sở Giang Hà, ngươi tuyệt đối không nghĩ tới, ngươi muốn hãm hại ta, kết quả lại là đưa cho ta một trận đại tạo hóa!\"\n" +
                "\n" +
                "Lý Trường Không kích động trong lòng không thôi, chiếm được Thôn Thiên Huyết Châu, Long Mạch nhập thể, nhường hắn thân có Thôn Thiên Huyết Mạch, có thể tu luyện Thôn Thiên Long Đế Quyết, từ nay về sau, có vô hạn khả năng.\n" +
                "\n" +
                "Lúc trước, hắn mặc dù là Chân Võ Môn Ngoại Môn Đệ Nhất Thiên Tài, tư chất cường đại, nhưng là cùng hiện tại hắn so ra, đơn giản như trăng sáng trước mặt huỳnh quang, không đáng giá nhắc tới."));


        list.add(new Story("DragonBall", R.drawable.dragonball, "Ở vào mênh \u200C mông vô bờ bên trong thế giới hắc ám.\n" +
                "\n" +
                "Một đạo toả ra trong sáng ánh sáng màu trắng ý thức, chính ở trong bóng tối lung tung không có mục đích bồng bềnh.\n" +
                "\n" +
                "Tia ý thức này không phải người khác, chính là Songoku!\n" +
                "\n" +
                "Nói chuẩn xác, là GT Songoku.\n" +
                "\n" +
                "Ở hắn bên trong thế giới kia, phát sinh không thể nào tưởng tượng được \u200C đại t·ai n·ạn, tà ác long chi loạn.\n" +
                "\n" +
                "Đang cùng mạnh nhất tà ác long, siêu cấp một tinh long lúc đối chiến, hắn bị phụ hướng nguồn năng lượng đạn thôn phệ sau liền đến đến nơi này.\n" +
                "\n" +
                "\"Nơi này không phải Địa phủ, đây là nơi nào?\" Songoku \u200C rất là nghi hoặc, hắn coi như c·hết, không phải nên đi đến Địa phủ à.\n" +
                "\n" +
                "Đột nhiên, như có như không một thanh âm, truyền vào trong tai của hắn.\n" +
                "\n" +
                "[ Songoku. . . Songoku. . . ] trong bóng tối có một đạo vô cùng quái lạ âm thanh, đang kêu gọi tên của hắn.\n" +
                "\n" +
                "\"Là ai?\" Nghe thấy có người đang kêu gọi tên của \u200C hắn, Songoku bắt đầu theo âm thanh đầu nguồn, hướng về hắc ám nơi sâu xa đi tới.\n" +
                "\n" +
                "Ở quá khứ không biết bao lâu sau đó. . .\n" +
                "\n" +
                "Hắc ám thế giới bên trong, đột nhiên bốc lên một vệt ánh sáng điểm.\n" +
                "\n" +
                "Songoku từng bước đi tới điểm sáng trước mặt, bản năng đưa tay ra.\n" +
                "\n" +
                "Ở hắn duỗi tay trong nháy mắt, này tia sáng chói mắt trong nháy mắt tăng vọt, đem hắn thôn phệ.\n" +
                "\n" +
                ". . .\n" +
                "\n" +
                "A kỷ 776 năm.\n" +
                "\n" +
                "Địa phủ.\n" +
                "\n" +
                "Bắc Kaio tinh lên.\n" +
                "\n" +
                "Này thế Songoku trước sau như một đi tới bắc Kaio tinh, thỉnh cầu bắc Kaio rèn luyện hắn, mà khi tu luyện vừa mới bắt đầu thời điểm, này thế Songoku đột nhiên mắt tối sầm lại, hôn mê đi.\n" +
                "\n" +
                "Bắc Kaio vô cùng kinh ngạc nhìn trước mắt đột nhiên ngất đi Songoku.\n" +
                "\n" +
                "Hắn còn tưởng rằng đây là Songoku cho mình mở chuyện cười nhỏ, có thể mãi đến tận ý niệm của hắn quét hình Songoku toàn thân, phát hiện liền tim đập đều đình chỉ sau đó, bắc sắc mặt của Kaio kịch biến.\n" +
                "\n" +
                "\"Này này, Goku \u200C ngươi đừng dọa ta.\" Bắc Kaio ý thức được đại sự không ổn.\n" +
                "\n" +
                "Ngay ở hắn vừa mới chuẩn bị cứu giúp Songoku thời điểm, ý niệm quét hình phát hiện Songoku trái tim lại bắt đầu lại từ đầu nhảy lên, đồng thời thân thể cũng xuất hiện nhỏ \u200C bé rung động.\n" +
                "\n" +
                "Chỉ thấy Songoku chậm rãi mở hai mắt ra, cái kia tràn ngập mờ mịt ánh mắt liếc nhìn bốn phía.\n" +
                "\n" +
                "Hắn giờ phút này, là Songoku, lại không phải Songoku, nói chuẩn xác, hắn là đến từ GT thế giới Songoku.\n" +
                "\n" +
                "Bắc Kaio, còn có bắc \u200C Kaio tinh. . . Các loại! Bắc Kaio tinh? !\n" +
                "\n" +
                "Chính mình không phải là bị một tinh long phụ hướng nguồn năng lượng đạn đánh g·iết sau, đi đến một vùng tăm \u200C tối thế giới sao?\n" +
                "\n" +
                "Mãi đến tận đột nhiên bị một đạo hào quang màu trắng bao phủ sau. . . Liền thành \u200C như bây giờ con.\n" +
                "\n" +
                "\"Hô ~! Goku ngươi thực sự là \u200C hù c·hết người, rõ ràng nói xong rồi tu luyện, kết quả vừa mới bắt đầu tu luyện liền hôn mê đi, ta còn tưởng rằng ngươi c·hết.\" Bắc Kaio được yêu quý đồ không có chuyện gì, từ bên hông móc ra một mảnh vải lau chùi trên mặt mồ hôi lạnh.\n" +
                "\n" +
                "Đều là bị Songoku cho \u200C sợ đến.\n" +
                "\n" +
                "Mặc dù đối với hắn mà nói, chính mình tên đồ nhi này c·hết cùng sống sót khác nhau, đơn giản chính là trên đỉnh đầu nhiều một vòng ánh sáng, nhưng sống sót chung quy là tốt.\n" +
                "\n" +
                "\"Kaio đại nhân? Còn có thân thể của ta, khôi phục?\" GT Songoku một mặt mờ mịt nhìn hướng bốn phía.\n" +
                "\n" +
                "Một giây sau, trong đầu hiện ra vô số ký ức, đầu đau như búa bổ cảm giác, khiến hắn sắc mặt kịch biến, thương hắn mồ hôi lạnh ứa ra.\n" +
                "\n" +
                "Hoãn một hồi lâu sau, sắc mặt của Songoku mờ mịt, ánh mắt mê ly, rõ ràng là chuyện ra sao.\n" +
                "\n" +
                "Hắn chọn đọc đến cái thế giới này Songoku ký ức, rõ ràng là chuyện ra sao.\n" +
                "\n" +
                "Hắn xuyên qua rồi, đi tới mười bốn năm trước thế giới.\n" +
                "\n" +
                "Nơi này, là đánh bại Ma Nhân Buu hai năm sau thế giới.\n" +
                "\n" +
                "\"Goku, ngươi không sao chứ?\" Bắc Kaio thấy thế, trong lòng sinh ra mấy phần lo lắng.\n" +
                "\n" +
                "\"Ta không có chuyện gì, Kaio đại nhân.\" Songoku đứng dậy, xoa xoa đau đớn trán, tiêu hóa trong đầu ký ức không trọn vẹn.\n" +
                "\n" +
                "\"Ngươi không có chuyện gì liền tốt, vừa nhưng là đem ta dọa cho phát sợ, ta còn tưởng rằng ngươi c·hết.\"\n" +
                "\n" +
                "\"Ngày hôm nay liền dứt khoát đừng tu luyện, nghỉ ngơi thật tốt đi, ngươi tình hình cũng không thích hợp tiếp tục tu luyện.\"\n" +
                "\n" +
                "Bắc Kaio lời \u200C nói ý vị sâu xa dặn Songoku.\n" +
                "\n" +
                "Hắn cũng không biết, trước mắt cái này Songoku, đã không \u200C còn là hắn biết rõ cái kia Songoku.\n" +
                "\n" +
                "\"Ừm.\" Songoku không chút do dự nào, gật đầu đồng ý nói.\n" +
                "\n" +
                "Như vậy thuận lợi khuyên bảo thành công, nhường bắc Kaio sửng sốt một chút, \u200C hắn làm sao cảm giác, ngày hôm nay Songoku, có chút không giống nhau lắm.\n" +
                "\n" +
                "Bình thường bất luận hắn khuyên như thế nào nói, Songoku đều sẽ một vị tiến hành rèn luyện, ai khuyên bảo đều vô dụng, nhưng ngày hôm nay Songoku nhưng như thế nghe khuyên, nhường bắc Kaio cảm thấy có chút khác thường.\n" +
                "\n" +
                "Nhưng hắn vẫn chưa suy nghĩ nhiều, nói không chắc là nhờ vào lần này sắp c·hết cho hắn một chút \u200C giáo huấn, nhường Songoku tỉnh lại đây.\n" +
                "\n" +
                ". . .\n" +
                "\n" +
                "Rất nhanh, mười \u200C mấy phút trôi qua.\n" +
                "\n" +
                "Songoku cũng tiếp nhận rồi chính mình xuyên qua trở lại mười bốn năm trước sự thực.\n" +
                "\n" +
                "[ tuy rằng không biết tại sao ta lại đột nhiên trở lại mười bốn năm trước, nhưng đã có cơ hội lần này, ta tuyệt đối sẽ không giẫm lên vết xe đổ! ] Songoku âm thầm hạ quyết tâm.\n" +
                "\n" +
                "Hắn thế giới kia bi kịch, bất luận làm sao đều muốn ngăn cản.\n" +
                "\n" +
                "Cho dù siêu cấp một tinh long xuất hiện lần nữa hắn cũng muốn dùng chính mình sức mạnh đem đối phương đánh đổ.\n" +
                "\n" +
                "Chỉ là Songoku không biết là, hắn trọng sinh cái thế giới này, cũng không phải nguyên bản thế giới quá khứ.\n" +
                "\n" +
                "Mà là một cái khác thời không, một cái cùng GT thế giới tuyệt nhiên thế giới khác nhau.\n" +
                "\n" +
                "Cho dù tà ác long thật sự xuất hiện, ở cái thế giới này cũng không tính là gì.\n" +
                "\n" +
                "Thu hồi tâm thần, Songoku chậm rãi bước hướng đi một khối đất trống.\n" +
                "\n" +
                "Hơi chuyển động ý nghĩ một chút, sức mạnh trong cơ thể chậm rãi bạo phát.\n" +
                "\n" +
                "Cuồn cuộn không ngừng màu vàng khí tức giống như dòng lũ giống như từ bên trong thân thể dâng trào ra.\n" +
                "\n" +
                "'Bùm bùm! !'\n" +
                "\n" +
                "Nương theo một trận điện quang màu vàng nổ tung, Songoku trong một chớp mắt hoàn thành biến thân, từ trạng thái bình thường lột xác thành \u200C siêu Saiya thứ nhất giai toàn công suất trạng thái.\n" +
                "\n" +
                "Tiếp theo, thể nội khổng lồ S tế bào bị kích thích lại lần nữa thăng hoa, hình thái lại lần nữa nghênh đón thăng hoa.\n" +
                "\n" +
                "Từ siêu Saiya thứ nhất giai toàn công suất thăng cấp thành siêu Saiya thứ hai giai đỉnh phong cuối cùng lột xác thành siêu Saiya thứ ba giai đỉnh phong.\n" +
                "\n" +
                "Bởi đối với biến thân nắm giữ đạt đến cực hạn duyên cớ, dù cho \u200C trực tiếp biến thành siêu Saiya thứ ba giai cũng sẽ không tạo thành quá lớn trôi mất năng lượng.\n" +
                "\n" +
                "Thế nhưng bởi vì thiếu hụt đuôi duyên cớ siêu Saiya thứ ba giai biến thân hình thái cũng không thể thời gian dài duy trì, năng lượng sẽ cuồn cuộn không ngừng trôi qua.\n" +
                "\n" +
                "\"Sức mạnh của ta bây giờ cũng chỉ có trình độ như thế này sao?\" Cảm thụ bên trong thân thể cái kia dâng trào vô ngần năng lượng, Songoku nhíu nhíu mày, tự lẩm bẩm.\n" +
                "\n" +
                "Thành thật mà nói, hắn bây giờ thực lực có chút quá yếu.\n" +
                "\n" +
                "Trình độ như thế này sức chiến đấu, so với hắn đã từng thực lực, liền trạng thái bình \u200C thường dưới một phần mười đều không đạt tới.\n" +
                "\n" +
                "Songoku dị dạng, bị bắc \u200C Kaio đặt ở trong mắt.\n" +
                "\n" +
                "Chẳng biết vì sao, hắn luôn cảm giác Songoku từ khi hôn mê sau khi tỉnh dậy, liền trở nên có chút kỳ quái.\n" +
                "\n" +
                "\"Ta nói, Goku, ngươi làm sao xem ra tâm sự nặng nề dáng vẻ.\" Bắc Kaio kiềm chế không được trong lòng hiếu kỳ, hỏi.\n" +
                "\n" +
                "Nghe vậy, Songoku thu hồi nỗi lòng, chuyển qua ánh mắt mặt hướng bắc Kaio, trên mặt lộ ra ý cười, hỏi: \"Là như vậy, Kaio đại nhân, ta nghĩ tới rồi một cái đột phá biện pháp tốt, nếu như có thể thành công nói không chắc có thể làm cho ta siêu việt siêu Saiya thứ ba giai cực hạn.\""));
        list.add(new Story("Totoro", R.drawable.totoro, " ông Kusakabe, chuyển đến một ngôi nhà cũ ở vùng quê Nhật Bản. Lý do họ chuyển đến đây là để sống gần bệnh viện, nơi mẹ của họ đang điều trị bệnh.\n" +
                "\n" +
                "Khi cả ba khám phá ngôi nhà mới, họ phát hiện ra những hạt bụi đen nhỏ (Susuwatari) – những linh hồn nhỏ bé sống trong những ngôi nhà bỏ hoang. Hàng xóm của họ là một bà lão già tốt bụng Bà Nanny và cháu trai của bà, Kanta, một cậu bé ngượng ngùng nhưng tốt bụng.\n" +
                "Một ngày nọ, Mei chơi một mình ngoài vườn và phát hiện ra hai sinh vật nhỏ màu trắng và xanh chạy vào rừng. Cô bé tò mò đi theo và rơi vào một cái hốc cây khổng lồ. Ở đó, cô gặp một sinh vật to lớn, lông xù, có nụ cười rộng – Totoro. Mei thích thú leo lên bụng Totoro và gọi nó là \"Totoro\" (cô bé phát âm sai từ Tororu, nghĩa là Troll). Sau khi ngủ quên trên bụng Totoro, Mei tỉnh dậy và thấy mình đang nằm trên bãi cỏ. Cô kể lại chuyện này cho Satsuki, nhưng chị gái không tin.\n" +
                "Một buổi tối mưa, khi hai chị em đang đợi cha đi làm về, Mei ngủ gật trên lưng Satsuki. Đúng lúc đó, Totoro xuất hiện, cầm một chiếc lá nhỏ trên đầu để che mưa. Nhìn thấy Totoro bị ướt, Satsuki đưa cho nó một chiếc dù. Totoro thích thú với âm thanh nước mưa rơi trên dù và nhảy cẫng lên, làm nước bắn tung tóe.\n" +
                "\n" +
                "Sau đó, Chiếc Xe Mèo (Catbus) – một con mèo khổng lồ có hình dáng như một chiếc xe buýt với đôi mắt phát sáng – xuất hiện để đón Totoro đi. Khi cha về, Satsuki kể lại câu chuyện cho ông, và ông tin rằng Totoro là một linh hồn rừng tốt bụng bảo vệ họ.\n" +
                "\n" +
                "Mei đi lạc\n" +
                "Một ngày nọ, hai chị em nhận được tin mẹ sẽ không thể về nhà như dự kiến vì bệnh tình trở nặng hơn. Mei rất buồn và bỏ đi một mình để mang bắp ngô đến bệnh viện cho mẹ. Khi không thấy em đâu, Satsuki lo lắng chạy khắp nơi tìm kiếm. Cô đến cầu xin Totoro giúp đỡ.\n" +
                "\n" +
                "Totoro không nói gì nhưng lập tức gọi Catbus. Satsuki lên xe, và Catbus đưa cô đến chỗ Mei đang ngồi khóc bên đường. Hai chị em ôm nhau vui mừng. Sau đó, Catbus đưa cả hai đến bệnh viện, nơi họ thấy mẹ vẫn khỏe mạnh và đang trò chuyện với cha. Họ lặng lẽ đặt trái bắp trước cửa sổ với dòng chữ \"Mẹ mau khỏe nhé\"."));
        list.add(new Story("Your Name", R.drawable.your_name, "Miyamizu Mitsuha (nữ) sống ở vùng quê Itomori và Tachibana Taki (nam) sống ở Tokyo đột ngột gặp một sự việc kỳ lạ vào năm lớp 11, đó là cứ cách vài ngày hai người lại đổi hồn cho nhau 1 ngày, khi trở về, ký ức của họ về ngày bị đổi hồn dần nhạt đi, nhưng họ không cách nào liên lạc với nhau được dù gọi điện hay gửi mail. Khi họ đã dần quen với việc này và nhớ được nhiều ký ức hơn, thì một ngày nọ Taki đột ngột không còn đổi hồn với Mitsuha nữa. Một thời gian dài trôi qua, cậu lo lắng và quyết định đến Itomori. Đến đó mới hay thị trấn Itomori đã bị sao chổi đâm trúng, làm chết gần hết số dân, trong đó có Mitsuha từ 3 năm trước. Như vậy là cậu và Mitsuha không chỉ vượt không gian mà còn cả thời gian nữa. Không bỏ cuộc, Taki tìm đến nơi linh thiêng nhất của Itomori, tìm bình rượu nhai – vật duy nhất còn lại của Mitsuha và uống nó, nhờ vậy cậu lại đổi hồn được với Mitsuha lần nữa vào thời điểm ngay sáng ngày sao chổi đâm. Qua người bà của Mitsuha, cậu biết được rất lâu về trước Itomori đã gặp tình trạng tương tự, tổ tiên dự đoán hiện tượng này sẽ lại xảy ra nên giao cho gia tộc Miyamizu vốn có nhiệm vụ giữ đền phải bảo vệ thị trấn. Cả bà và mẹ Mitsuha đều từng được đổi hồn như vậy. Cậu còn biết hôm trước Mitsuha đã lên Tokyo tìm mình, nhưng cậu của 3 năm trước vẫn chưa quen cô nên không nhận ra cô. Taki tranh thủ nhờ 2 người bạn thân của Mitsuha giúp mình sơ tán dân chúng trước buổi tối. Rồi cậu chạy đến khu vực linh thiêng nọ – nơi có lẽ hiện giờ của 3 năm sau Mitsuha đang đứng trong cơ thể cậu. Điều kỳ diệu xảy ra, tại đó, hai người đã gặp được nhau. Sau khi trò chuyện, hồn ai trở về xác người ấy. Mitsuha tiếp tục sự nghiệp sơ tán Taki đã khơi ra, tuy gặp chút rắc rối nhưng cuối cùng cũng thành công, không ai trong thị trấn phải chết cả. Thế nhưng sau đó, ký ức hai người bắt đầu biến mất, cuối cùng đến cái tên của nhau cũng không nhớ, họ chỉ cảm giác có một người mình không muốn quên và nhất định phải gặp. Một thời gian sau, khi Taki đã đi làm và Mitsuha lên Tokyo làm việc, hai người tình cờ lướt qua nhau, dù không còn nhớ gì nhưng cả hai đều có cảm giác kia chính là người mình đang tìm. Họ ngoảnh nhìn lại và đồng thanh hỏi nhau “Tên của cậu là…”."));

        list.add(new Story("Shin", R.drawable.shin, "Câu chuyện bắt đầu khi cư dân của Kasukabe, bao gồm gia đình Nohara, bạn bè của Shin-chan và thậm chí cả cô giáo ở trường mẫu giáo, bắt đầu trải qua những giấc mơ kỳ lạ và sống động. Ban đầu, ai cũng thích thú vì họ có thể làm những điều không tưởng trong giấc mơ như bay lượn, biến thành siêu nhân hay sống trong thế giới thần tiên. Tuy nhiên, mọi thứ dần trở nên kỳ quái khi một số người không thể thức dậy sau giấc mơ, họ bị mắc kẹt trong một không gian mà không ai hiểu được.\n" +
                "\n" +
                "Shin-chan trong một giấc mơ của mình gặp một cô gái bí ẩn tên là Sakuran. Cô bé có khả năng kiểm soát một phần giấc mơ và cảnh báo Shin rằng một thế lực đáng sợ tên là Yumemi đang cố gắng biến tất cả giấc mơ đẹp thành ác mộng vĩnh viễn. Khi Shin tỉnh dậy, cậu nhận ra những gì xảy ra trong giấc mơ không chỉ là tưởng tượng, mà có thật. Dần dần, nhiều người xung quanh bắt đầu ngủ mê man và không thể tỉnh lại, bao gồm cả cha mẹ của Shin-chan.\n" +
                "\n" +
                "Cậu bé quyết định cùng nhóm bạn thân Kazama, Nene, Masao và Bo bước vào thế giới giấc mơ để tìm hiểu chuyện gì đang xảy ra. Trong giấc mơ, họ phát hiện ra một vương quốc kỳ diệu, nơi mọi thứ đều có thể trở thành hiện thực theo trí tưởng tượng của con người. Shin-chan có thể chạy nhanh như siêu nhân, Kazama trở thành một thiên tài thực thụ, Nene có thể triệu hồi chiếc búa khổng lồ, Masao không còn nhút nhát mà trở nên mạnh mẽ, còn Bo lại có khả năng điều khiển những vật kỳ lạ.\n" +
                "\n" +
                "Nhưng rồi, thế lực Yumemi xuất hiện, làm đảo lộn thế giới giấc mơ bằng cách gieo rắc nỗi sợ hãi vào tâm trí mọi người. Những giấc mơ đẹp bị biến thành ác mộng kinh hoàng. Các nhân vật bị rượt đuổi bởi những con quái vật khổng lồ, lạc vào những khu rừng tối tăm không lối thoát. Đặc biệt, Shin-chan bị cuốn vào một không gian kỳ lạ, nơi cậu nhìn thấy những hình ảnh phản chiếu về chính mình nhưng trong trạng thái đáng sợ.\n" +
                "\n" +
                "Khi nhóm của Shin-chan bị dồn vào đường cùng, Sakuran xuất hiện và tiết lộ rằng cô chính là một phần của thế giới giấc mơ, được tạo ra để bảo vệ sự cân bằng giữa những giấc mơ đẹp và những ác mộng. Nhưng giờ đây, Yumemi đã quá mạnh mẽ và đang cố gắng biến thế giới này thành một nơi tối tăm mãi mãi. Sakuran cần sự giúp đỡ của Shin và bạn bè để đánh bại Yumemi, nhưng chỉ có cách phá vỡ quy tắc giấc mơ – nghĩa là Shin phải làm điều mà cậu giỏi nhất: gây rối.\n" +
                "\n" +
                "Bằng trí tưởng tượng phong phú và sự lầy lội vốn có, Shin-chan bắt đầu tạo ra những tình huống không ai ngờ tới: cậu biến Yumemi thành một món sushi khổng lồ, biến các con quái vật thành đồ chơi, thậm chí còn tự tạo ra một phiên bản to lớn của chính mình để đấu với Yumemi. Các bạn của Shin cũng sử dụng sức mạnh giấc mơ để giúp đỡ. Cuối cùng, bằng một cú lắc mông huyền thoại, Shin-chan đã phá tan thế giới ác mộng và đưa mọi người trở về giấc mơ bình thường.\n" +
                "\n" +
                "Sakuran tạm biệt Shin-chan, nói rằng cô sẽ tiếp tục bảo vệ thế giới giấc mơ, còn Shin-chan và mọi người tỉnh dậy an toàn. Khi mọi người nghĩ rằng mọi chuyện đã kết thúc, Shin-chan lại vô tình ngủ quên trên bàn ăn, và lần này cậu lại bước vào một giấc mơ mới, nhưng có vẻ là... một thế giới toàn đồ ăn?! Câu chuyện kết thúc bằng hình ảnh Shin mơ màng cười khoái chí khi ngủ, trong khi mẹ Misae nhìn cậu bằng ánh mắt “chịu hết nổi”.\n" +
                "\n" +
                "Bộ phim mang lại những tràng cười sảng khoái nhưng cũng truyền tải thông điệp về sự cân bằng giữa những giấc mơ đẹp và thực tế, cũng như sức mạnh của trí tưởng tượng và tinh thần lạc quan trong mọi hoàn cảnh."));

        list.add(new Story("Xoát thành tựu, nhưng đệ tứ thiên tai", R.drawable.steve, "Sơ thần ánh mặt trời tưới xuống, Yokohama nơi nào đó đường phố một mảnh yên tĩnh.\n" +
                "\n" +
                "Này phân yên tĩnh thực không tầm thường, bởi vì liền ở mấy phút đồng hồ trước, nơi này vẫn là hai hỏa Mafia sống mái với nhau hiện trường. Giờ này khắc này, này hai hỏa giằng co Mafia như cũ không có rời đi, chỉ là không hẹn mà cùng mà giơ lên trong tay thương, cảnh giác mà nhắm ngay chiến trường trung ương không hề dấu hiệu, đột nhiên xuất hiện đầu bạc thiếu niên.\n" +
                "\n" +
                "Làm bị họng súng chỉ vào đối tượng, đầu bạc thiếu niên trên mặt lại không có một tia sợ hãi, bởi vì hắn căn bản liền không có chú ý tới những cái đó thương, hắn sở hữu lực chú ý toàn bộ bị chính mình trên người biến hóa hấp dẫn đi rồi.\n" +
                "\n" +
                "Này mười căn thon dài đồ vật là cái gì?\n" +
                "\n" +
                "Hắn nâng lên chính mình đôi tay, nhìn chằm chằm mười căn ngón tay lâm vào nghi hoặc —— hắn khối vuông trợ thủ đắc lực đâu?\n" +
                "\n" +
                "Hắn kêu Steve, đến từ 《Minecraft》 thế giới. Đó là một cái lấy khối vuông làm cơ sở bổn cấu thành đơn vị hộp cát sinh tồn trò chơi, ngay cả chính hắn đều là một cái cao cách khối vuông người.\n" +
                "\n" +
                "Đúng vậy, Steve phi thường rõ ràng chính mình nơi thế giới là một cái trò chơi thế giới, chính mình còn lại là ở đông đảo MC người chơi sở sắm vai Steve ý thức tụ hợp sau sở ra đời tồn tại.\n" +
                "\n" +
                "Này đó là hắn trong đầu ngày nọ sinh thành “Tri thức” nói cho hắn.\n" +
                "\n" +
                "Đương nhiên rồi, trò chơi thế giới, ý thức tụ hợp thể là cái gì, Steve không biết, bởi vì “Tri thức” chỉ nói cho hắn danh từ.\n" +
                "\n" +
                "Đến nỗi trò chơi thế giới ngoại thế giới là cái gì? —— kia khẳng định cũng là trò chơi thế giới!\n" +
                "\n" +
                "Steve cảm thấy này đó đều không quan trọng. Dù sao hắn đối chính mình sinh hoạt thực vừa lòng, hắn có thể trải qua các loại bất đồng thế giới, thể hội các loại bất đồng mạo hiểm, xây dựng ra các loại hùng vĩ tráng lệ kiến trúc.\n" +
                "\n" +
                "Tựa như lần này, hắn ở “Tri thức” dẫn đường hạ, tìm kiếm đến đặc thù khối vuông dựng một cái truyền tống môn, xuyên qua sau liền tới tới rồi nơi này.\n" +
                "\n" +
                "Đây là một cái thế giới mới, hắn muốn bắt đầu tân sinh tồn mạo hiểm!\n" +
                "\n" +
                "Cho nên, này mười căn gậy gộc rốt cuộc là cái gì? Chưa bao giờ gặp qua ngón tay Steve ở tự hỏi một sự kiện —— này đó gậy gộc có thể cùng thiết thỏi hợp thành rìu, cái cuốc sao?\n" +
                "\n" +
                "Hắn trong đầu hiện ra chính mình trên tay đồng thời trang bị rìu, cuốc chim, cái cuốc cùng kiếm cảnh tượng, không biết có thể hay không tiết kiệm được ba lô ô vuông.\n" +
                "\n" +
                "Steve bắt đầu kiểm tra chính mình trạng thái.\n" +
                "\n" +
                "Ở hắn tầm nhìn phía dưới xuất hiện hai hàng trị số:\n" +
                "\n" +
                "【 huyết lượng 20/20】【 mức độ no 20/20】\n" +
                "\n" +
                "【 cấp bậc 0】\n" +
                "\n" +
                "Nhất phía dưới còn có 9 cái ô vuông. Chỉ có tiền tam cái là bình thường ô vuông, còn lại sáu cách thượng bị một phen khóa khóa lại, đại biểu chỉ có tam cách mau lẹ ba lô lan có thể dùng.\n" +
                "\n" +
                "Hắn lại click mở chính mình trạng thái lan, không trung giả thuyết giao diện triển khai. Là một cái ngăn nắp không trong suốt giao diện, phân thành mấy cái khu khối —— toàn thân triển lãm, trang bị lan, 2X2 giản dị hợp thành đài cùng ba lô không gian.\n" +
                "\n" +
                "Suốt 27 cái ba lô không gian cùng phía trước mau lẹ ba lô lan giống nhau bị khóa lại.\n" +
                "\n" +
                "Thoạt nhìn lần này thế giới không riêng chở khách 【 huyết lượng mức độ no trị số biểu hiện mod】, còn vì gia tăng khó khăn chở khách đặc thù mod, lúc sau ba lô không gian yêu cầu điều kiện giải khóa.\n" +
                "\n" +
                "Steve thuần thục mà phân tích, theo sau lại đem tầm mắt quét tới rồi góc trái phía trên, chính mình toàn thân trên bản vẽ, lộ ra ghét bỏ thần sắc —— cái này làn da hảo kỳ quái.\n" +
                "\n" +
                "Toàn thân triển lãm là một cái đầu bạc lục mắt thiếu niên, sắc mặt tái nhợt, dáng người mảnh khảnh, ăn mặc lược hiện to rộng thanh màu lam áo sơmi cùng một cái tím màu lam quần.\n" +
                "\n" +
                "Tuy rằng nhan sắc phối hợp thoạt nhìn xác thật thực không tồi…… Nhưng vì cái gì là viên?\n" +
                "\n" +
                "Làm một cái khối vuông người, hắn phi thường không thói quen không có góc cạnh đầu cùng thân thể.\n" +
                "\n" +
                "Steve tắt đi trạng thái lan, bắt đầu cẩn thận quan sát quanh thân tình huống. Hắn phát hiện chính mình tựa hồ thân ở với hai cái trận doanh giao chiến trung tâm, mà kia hai cái trận doanh người, hơn nữa chung quanh kiến trúc, đều…… Dị thường rõ ràng, độ phân giải cao không ít, hơn nữa đều có đường cong, rất ít có cách ngay ngắn chính tồn tại.\n" +
                "\n" +
                "Đánh tài chất bao thêm quang ảnh? Có như vậy nhiều hình tròn, hẳn là còn bỏ thêm cái gì mod đi?\n" +
                "\n" +
                "Steve suy đoán. Hắn đã từng lịch quá một ít thế giới rõ ràng độ phi thường cao, khi đó hắn trong đầu tự nhiên sinh thành “Tri thức” nói cho hắn, đây là mod cùng tài chất bao, người trước là đối trò chơi trình tự tiến hành một loại sửa chữa hoặc là tăng cường, gia tăng trò chơi thú vị tính; người sau tắc có thể thay đổi vật phẩm vẻ ngoài, tăng thêm mỹ quan tính.\n" +
                "\n" +
                "Steve tiếp tục nghiên cứu chính mình hình tròn thân thể, hắn đột nhiên phát hiện thân thể của mình tương so với phía trước…… Có thể làm ra càng nhiều động tác, chẳng lẽ còn có gia tăng động tác mod sao?\n"
                ));
        return list;
    }

    private void addControls() {
        toolbar = findViewById(R.id.toolbar);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        MenuItem itemSearch = menu.findItem(R.id.mnsearch);
        SearchView searchView = (SearchView) itemSearch.getActionView();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                mUserAdapter.getFilter().filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                mUserAdapter.getFilter().filter(newText);
                return false;
            }
        });
        return true;
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        String mnTitle= (String) item.getTitleCondensed();
        if (mnTitle.equals( "Help" )) {
            Intent intent= new Intent(TrangchuActivity.this, InfoActivity.class);

            startActivity(intent);
        }
        if (mnTitle.equals( "Home" )) {
            Intent intent= new Intent(TrangchuActivity.this, TrangchuActivity.class);
            startActivity(intent);
        }



        return super.onOptionsItemSelected(item);

    }
}
