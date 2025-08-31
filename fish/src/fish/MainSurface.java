package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.JPanel;

public class MainSurface extends JPanel {
    // Layer change modes
    private final static int CHANGE_MODE_UPDATE = 0;
    private final static int CHANGE_MODE_ADD = 1;
    private final static int CHANGE_MODE_REMOVE = 2;

    // Map of layers to Drawable lists
    private HashMap<Integer, ArrayList<Drawable>> picLayer = new HashMap<>();
    private HashMap<Integer, ArrayList<Drawable>> addPicLayer = new HashMap<>(), removePicLayer = new HashMap<>();
    private boolean changeLayer = false;
    private int picLayerId[] = new int[0];

    private Paint paint;
    private OnDrawThread odt;

    public MainSurface() {
        setSize(GamingInfo.getGamingInfo().getScreenWidth(), GamingInfo.getGamingInfo().getScreenHeight());
        paint = canvas.getPaint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        odt = new OnDrawThread(this);
    }

    public void action() throws Exception {
        odt.start();
    }

    /**
     * Called to draw the current frame.
     */
    public void onDraw(Canvas canvas) {
        updatePicLayer(CHANGE_MODE_UPDATE, 0, null);

        for (int id : picLayerId) {
            for (Drawable drawable : picLayer.get(id)) {
                drawable.onDraw(canvas, paint);
            }
        }
    }

    /**
     * Update the layers by adding/removing/updating drawables.
     * Thread-safe.
     */
    private synchronized void updatePicLayer(int mode, int layerId, Drawable draw) {
        switch (mode) {
            case CHANGE_MODE_UPDATE:
                if (changeLayer) {
                    // Add new drawables
                    for (Integer id : addPicLayer.keySet()) {
                        for (Drawable d : addPicLayer.get(id)) {
                            if (this.picLayer.get(id) == null) {
                                this.picLayer.put(id, new ArrayList<>());
                                updateLayerIds(id);
                            }
                            this.picLayer.get(id).add(d);
                        }
                    }
                    addPicLayer.clear();

                    // Remove drawables
                    for (Integer id : removePicLayer.keySet()) {
                        for (Drawable d : removePicLayer.get(id)) {
                            try {
                                this.picLayer.get(id).remove(d);
                            } catch (Exception e) {
                                System.out.println("Layer data missing: " + id);
                            }
                        }
                    }
                    removePicLayer.clear();
                    changeLayer = false;
                }
                break;
            case CHANGE_MODE_ADD:
                ArrayList<Drawable> al = addPicLayer.get(layerId);
                if (al == null) {
                    al = new ArrayList<>();
                    addPicLayer.put(layerId, al);
                }
                al.add(draw);
                changeLayer = true;
                break;
            case CHANGE_MODE_REMOVE:
                ArrayList<Drawable> al1 = removePicLayer.get(layerId);
                if (al1 == null) {
                    al1 = new ArrayList<>();
                    removePicLayer.put(layerId, al1);
                }
                al1.add(draw);
                changeLayer = true;
                break;
        }
    }

    /**
     * Add a Drawable to a specified layer.
     */
    public void putDrawablePic(int layer, Drawable pic) {
        if (pic == null) {
            System.out.println("Drawable is null for layer: " + layer);
            return;
        }
        updatePicLayer(CHANGE_MODE_ADD, layer, pic);
    }

    /**
     * Remove a Drawable from a specified layer.
     */
    public void removeDrawablePic(int layer, Drawable pic) {
        if (pic == null) {
            System.out.println("Drawable is null for layer: " + layer);
            return;
        }
        updatePicLayer(CHANGE_MODE_REMOVE, layer, pic);
    }

    /**
     * Update the list of layer IDs when a new one is added.
     */
    private void updateLayerIds(int newLayerId) {
        if (picLayerId.length == 0) {
            picLayerId = new int[1];
            picLayerId[0] = newLayerId;
        } else {
            int picLayerIdFlag[] = new int[picLayerId.length + 1];
            for (int i = 0; i < picLayerId.length; i++) {
                if (picLayerId[i] > newLayerId) {
                    for (int f = picLayerIdFlag.length - 1; f > i; f--) {
                        picLayerIdFlag[f] = picLayerId[f - 1];
                    }
                    picLayerIdFlag[i] = newLayerId;
                    break;
                } else {
                    picLayerIdFlag[i] = picLayerId[i];
                }
                if (i == picLayerId.length - 1) {
                    picLayerIdFlag[picLayerIdFlag.length - 1] = newLayerId;
                }
            }
            this.picLayerId = picLayerIdFlag;
        }
    }

    // Inner canvas implementation
    private JCanvas canvas = new JCanvas();

    @Override
    public synchronized void paint(Graphics g) {
        g.drawImage(canvas.getCanvas(), 0, 0, null);
    }

    public synchronized Canvas lockCanvas() {
        return canvas;
    }

    public void unlockCanvasAndPost(Canvas canvas) {
        repaint();
    }

    private class JCanvas implements Canvas {
        private BufferedImage canvas = new BufferedImage(GamingInfo.getGamingInfo().getScreenWidth(),
                GamingInfo.getGamingInfo().getScreenHeight(), BufferedImage.TYPE_4BYTE_ABGR);
        private JPaint paint = new JPaint(canvas);

        public Paint getPaint() {
            return paint;
        }

        public BufferedImage getCanvas() {
            return canvas;
        }

        @Override
        public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
            this.paint.getGraphics().drawImage(bitmap.getImage(), ((JMatrix) matrix).trans, null);
        }

        @Override
        public void drawBitmap(Bitmap bitmap, float x, float y, Paint paint) {
            this.paint.getGraphics().drawImage(bitmap.getImage(), (int) x, (int) y, null);
        }

        public class JPaint implements Paint {
            Graphics2D graphics;

            public JPaint(BufferedImage canvas) {
                graphics = (Graphics2D) canvas.getGraphics();
            }

            @Override
            public void setTypeface(Object obj) {
            }

            public Graphics2D getGraphics() {
                return graphics;
            }

            @Override
            public void setAntiAlias(boolean tf) {
                if (tf) {
                    RenderingHints qualityHints = graphics.getRenderingHints();
                    if (qualityHints == null) {
                        qualityHints = new RenderingHints(RenderingHints.KEY_ANTIALIASING,
                                RenderingHints.VALUE_ANTIALIAS_ON);
                        graphics.setRenderingHints(qualityHints);
                    } else {
                        qualityHints.put(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    }
                    qualityHints.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                    qualityHints.put(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                    qualityHints.put(RenderingHints.KEY_ALPHA_INTERPOLATION,
                            RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
                    qualityHints.put(RenderingHints.KEY_ALPHA_INTERPOLATION,
                            RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
                }
            }

            @Override
            public void setFilterBitmap(boolean tf) {
            }

            @Override
            public void setDither(boolean tf) {
                if (tf) {
                    RenderingHints qualityHints = graphics.getRenderingHints();
                    if (qualityHints == null) {
                        qualityHints = new RenderingHints(RenderingHints.KEY_DITHERING,
                                RenderingHints.VALUE_DITHER_ENABLE);
                        graphics.setRenderingHints(qualityHints);
                    } else {
                        qualityHints.put(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
                    }
                    qualityHints.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                }
            }

            @Override
            public void setTextSize(int size) {
            }

            @Override
            public void setColor(int color) {
            }
        }
    }

    public class OnDrawThread extends Thread {
        private MainSurface surface;
        private int drawSpeed;

        public OnDrawThread(MainSurface surface) {
            super();
            this.surface = surface;
            drawSpeed = 1000 / Constant.ON_DRAW_SLEEP;
        }

        public void run() {
            super.run();
            Canvas canvas = null;
            while (GamingInfo.getGamingInfo().isGaming()) {
                try {
                    canvas = lockCanvas();
                    if (canvas != null) {
                        surface.onDraw(canvas);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    try {
                        unlockCanvasAndPost(canvas);
                    } catch (Exception e) {
                    }
                }
                try {
                    Thread.sleep(drawSpeed);
                } catch (Exception e) {
                }
            }
        }
    }
}

