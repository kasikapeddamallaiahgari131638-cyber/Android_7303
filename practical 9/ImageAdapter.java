package com.sam.gridview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

public class ImageAdapter extends BaseAdapter {

    private final Context context;

    private final int[] data = {
            R.drawable.india,
            R.drawable.afghanistan,
            R.drawable.australia,
            R.drawable.japan,
            R.drawable.canada,
            R.drawable.russia,
            R.drawable.fiji,
            R.drawable.iceland
    };

    public ImageAdapter(Context context) {
        this.context = context;
    }

    @Override
    public int getCount() {
        return data.length;
    }

    @Override
    public Object getItem(int position) {
        return data[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ImageView imageView;

        if (convertView == null) {
            imageView = new ImageView(context);

            imageView.setLayoutParams(
                    new ViewGroup.LayoutParams(
                            250,
                            200
                    )
            );

            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }

        imageView.setImageResource(data[position]);

        return imageView;
    }
}