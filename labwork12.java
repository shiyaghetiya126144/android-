package com.nm.gridview1;

import android.content.Context;
import android.provider.ContactsContract;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;

import androidx.annotation.Nullable;

public class ImageAdaptor extends BaseAdapter {
    Context cnt;

    public ImageAdaptor(MainActivity mainActivity){
        cnt = mainActivity;
    }
    @Override
    public int getCount() {
        return data.length;
    }

    @Override
    public Object getItem(int position) {
        return data.length;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView = new ImageView(cnt);
        imageView.setImageResource(data[position]);
        return imageView;
    }

private int[] data = {
            R.drawable.india,
            R.drawable.afganistan,
            R.drawable.australia,
            R.drawable.fiji,
            R.drawable.canada,
            R.drawable.iceland,
            R.drawable.israel,
            R.drawable.japan,

};
}
