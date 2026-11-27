package com.example.doctruyen;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> implements Filterable {

    private Context mContext;
    private List<Story> mListStory;
    private List<Story> mListStoryOld;


    //lọc, tìm kiếm, hoặc cập nhật danh sách truyện trên giao diện
    public UserAdapter(Context mContext) {
        this.mContext = mContext;
    }

    public UserAdapter(Context mContext, List<Story> mListStory) {
        this.mContext = mContext;
        this.mListStory = mListStory;
        this.mListStoryOld = new ArrayList<>(mListStory); // Tránh bị lỗi khi lọc dữ liệu
    }

    public void setData(List<Story> list) {
        this.mListStory = list;
        this.mListStoryOld = new ArrayList<>(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        Story story = mListStory.get(position);
        if (story == null) {
            return;
        }

        holder.textViewname1.setText(story.getName());
        holder.imageView.setImageResource(story.getImageResId()); // Cập nhật hình ảnh

        // Bắt sự kiện click vào truyện
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, StoryDetaiActivity2.class);
            intent.putExtra("title", story.getName());
            intent.putExtra("content", story.getContent());

            // Chuyển resource ID thành Bitmap
            Bitmap bitmap = BitmapFactory.decodeResource(mContext.getResources(), story.getImageResId());

            // Chuyển ảnh bitmap sang chuỗi Base64 để truyền đi
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);
            byte[] byteArray = baos.toByteArray();
            String encodedImage = Base64.encodeToString(byteArray, Base64.DEFAULT);

         //   intent.putExtra("image", encodedImage);
            intent.putExtra("imageResId", story.getImageResId()); // ✅ Truyền ID ảnh

            mContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return (mListStory != null) ? mListStory.size() : 0;
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        private ImageView imageView;
        private TextView textViewname1;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.image1);
            textViewname1 = itemView.findViewById(R.id.textviewname1);
        }
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                String strSearch = constraint.toString();
                if (strSearch.isEmpty()) {
                    mListStory = new ArrayList<>(mListStoryOld);
                } else {
                    List<Story> list = new ArrayList<>();
                    for (Story story : mListStoryOld) {
                        if (story.getName().toLowerCase().contains(strSearch.toLowerCase())) {
                            list.add(story);
                        }
                    }
                    mListStory = list;
                }
                FilterResults filterResults = new FilterResults();
                filterResults.values = mListStory;
                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                mListStory = (List<Story>) results.values;
                notifyDataSetChanged();
            }
        };
    }
}
