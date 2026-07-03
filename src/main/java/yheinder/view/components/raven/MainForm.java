package yheinder.view.components.raven;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.formdev.flatlaf.util.Animator;
import com.formdev.flatlaf.util.CubicBezierEasing;
import com.formdev.flatlaf.util.UIScale;
import yheinder.view.components.paneles.cotizacion.cotizar;
import yheinder.view.components.paneles.vendedores;
import yheinder.view.components.raven.menu.FormTarget;
import yheinder.view.components.raven.menu.Menu;
import yheinder.view.components.raven.menu.MenuAction;

import javax.swing.JButton;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.ComponentOrientation;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager;

/**
 *
 * @author Raven
 * @modified yheinder
 */
public class MainForm extends JLayeredPane {
  private final FormTarget formTarget;

  public MainForm(FormTarget formTarget) {
    this.formTarget = formTarget;
    init();
    initMenuAnimation();
  }

  private void init() {
    setBorder(new EmptyBorder(5, 5, 5, 5));
    setLayout(new MainFormLayout());
    menu = new Menu();
    setSelectedMenu(1,0);
    panelBody = new JPanel(new BorderLayout());
    initMenuArrowIcon();
    menuButton.putClientProperty(FlatClientProperties.STYLE, ""
      + "background:$Menu.button.background;"
      + "arc:999;"
      + "focusWidth:0;"
      + "borderWidth:0");

    // ACCIÓN DEL BOTÓN RECTIFICADA
    menuButton.addActionListener(e -> {
      if (menuAnimator.isRunning()) {
        menuAnimator.stop(); // Detiene la animación en curso si el usuario hace clic rápido
      }

      // Alternar el estado objetivo del menú
      forward = !menu.isMenuFull();  // Si está expandido va hacia adelante (0->1), si no, hacia atrás

      // AJUSTE OPCIONAL: Calcula el tiempo restante según la posición actual para evitar saltos de velocidad
      int duracionBase = 250;
      int nuevaDuracion = forward
        ? (int) (duracionBase * (1.0f - currentProgress))
        : (int) (duracionBase * currentProgress);

      menuAnimator.setDuration(Math.max(nuevaDuracion, 10)); // Cambia la duración dinámicamente
      menuAnimator.start(); // Inicia la animación en la dirección correspondiente
    });

    initMenuEvent();
    setLayer(menuButton, JLayeredPane.POPUP_LAYER);
    add(menuButton);
    add(menu);
    add(panelBody);

    showForm(new cotizar());
  }

  @Override
  public void applyComponentOrientation(ComponentOrientation o) {
    super.applyComponentOrientation(o);
    initMenuArrowIcon();
  }

  private void initMenuArrowIcon() {
    if (menuButton == null) {
      menuButton = new JButton();
    }
    String icon = (getComponentOrientation().isLeftToRight()) ? "menu_left.svg" : "menu_right.svg";
    menuButton.setIcon(new FlatSVGIcon("icons/" + icon, 0.8f));
  }

  //-----------METODO PARA CAMBIAR VENTANA EN EL PANELBODY
  private void initMenuEvent() {
    menu.addMenuEvent((int index, int subIndex, MenuAction action) -> {
      if (index == 0) {
        //formTarget.changeForm(new FormDashboard());
      } else if (index == 1) {
        formTarget.changeForm(new cotizar());
      } else if (index == 2) {
        //formTarget.changeForm(new FormRead());
      } else if (index == 3) {
        if (subIndex == 1) {
          //formTarget.changeForm(new cotizar());
        }
      } else if (index == 4) {
        formTarget.changeForm(new vendedores());
      } else {
        action.cancel();
      }
    });
  }

  private void setMenuFull(boolean full) {
    String icon;
    if (getComponentOrientation().isLeftToRight()) {
      icon = (full) ? "menu_left.svg" : "menu_right.svg";
    } else {
      icon = (full) ? "menu_right.svg" : "menu_left.svg";
    }
    menuButton.setIcon(new FlatSVGIcon("icons/" + icon, 0.8f));
    menu.setMenuFull(full);
    revalidate();
  }

  public void hideMenu() {
    menu.hideMenuItem();
  }

  public void showForm(Component component) {
    panelBody.removeAll();
    panelBody.add(component);
    panelBody.repaint();
    panelBody.revalidate();
  }

  public void setSelectedMenu(int index, int subIndex) {
    menu.setSelectedMenu(index, subIndex);
  }

  // CONFIGURACIÓN DEL ANIMATOR RECTIFICADA
  private void initMenuAnimation() {
    miLayout = (MainFormLayout) getLayout();

    menuAnimator = new Animator(250, new Animator.TimingTarget() {
      @Override
      public void timingEvent(float fraction) {
        // Invertimos el progreso si la animación va en retirada (reversa)
        currentProgress = forward ? fraction : (1.0f - fraction);

        // Pasamos el progreso real calculado al Layout Manager
        miLayout.setAnimatedProgress(currentProgress);

        // Forzamos el rediseño dinámico en cada frame
        revalidate();
        repaint();
      }

      @Override
      public void begin() {}

      @Override
      public void end() {
        // Al finalizar la animación, aplicamos el estado definitivo al menú de forma segura
        setMenuFull(forward);
      }
    });

    menuAnimator.setInterpolator(CubicBezierEasing.EASE_IN);
  }

  //---------- VARIABLES DE ANIMACIÓN CORREGIDAS -----------//
  private Animator menuAnimator;
  private boolean forward = false;       // Dirección del hilo de animación
  private float currentProgress = 1.0f; // Guarda la posición exacta actual de la transición
  private MainFormLayout miLayout;
  //-------------------------------------------------------//

  private Menu menu;
  private JPanel panelBody;
  private JButton menuButton;

  private class MainFormLayout implements LayoutManager {
    private float animatedProgress = 1.0f; // 0.0f = Contraído, 1.0f = Expandido

    public void setAnimatedProgress(float progress) {
      this.animatedProgress = progress;
    }

    @Override
    public void addLayoutComponent(String name, Component comp) {}

    @Override
    public void removeLayoutComponent(Component comp) {}

    @Override
    public Dimension preferredLayoutSize(Container parent) {
      synchronized (parent.getTreeLock()) {
        return new Dimension(5, 5);
      }
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
      synchronized (parent.getTreeLock()) {
        return new Dimension(0, 0);
      }
    }

    @Override
    public void layoutContainer(Container parent) {
      synchronized (parent.getTreeLock()) {
        boolean ltr = parent.getComponentOrientation().isLeftToRight();
        Insets insets = UIScale.scale(parent.getInsets());
        int x = insets.left;
        int y = insets.top;
        int width = parent.getWidth() - (insets.left + insets.right);
        int height = parent.getHeight() - (insets.top + insets.bottom);

        int minW = UIScale.scale(menu.getMenuMinWidth());
        int maxW = UIScale.scale(menu.getMenuMaxWidth());

        // Interpolación matemática del ancho usando el progreso animado
        int menuWidth = minW + Math.round((maxW - minW) * animatedProgress);

        int menuX = ltr ? x : x + width - menuWidth;
        menu.setBounds(menuX, y, menuWidth, height);

        int menuButtonWidth = menuButton.getPreferredSize().width;
        int menuButtonHeight = menuButton.getPreferredSize().height;
        int menubX;

        // Interpolación del botón flotante para acompañar el deslizamiento
        float buttonFactor = 0.3f + ((0.5f - 0.3f) * animatedProgress);
        float buttonFactorRTL = 0.7f - ((0.7f - 0.5f) * animatedProgress);

        if (ltr) {
          menubX = (int) (x + menuWidth - (menuButtonWidth * buttonFactor));
        } else {
          menubX = (int) (menuX - (menuButtonWidth * buttonFactorRTL));
        }

        menuButton.setBounds(menubX, UIScale.scale(30), menuButtonWidth, menuButtonHeight);

        int gap = UIScale.scale(5);
        int bodyWidth = width - menuWidth - gap;
        int bodyHeight = height;
        int bodyx = ltr ? (x + menuWidth + gap) : x;
        int bodyy = y;

        panelBody.setBounds(bodyx, bodyy, bodyWidth, bodyHeight);
      }
    }
  }
}