// // package DamSystem;

// // class AstPrinter implements Expr.Visitor<String> {
// //   String print(Expr expr) {
// //     return expr.accept(this);
// //   }

// //   @Override
// //   public String visitBinaryExpr(Expr.Binary expr) {
// //     return parenthesize(expr.operator.lexeme,
// //                         expr.left, expr.right);
// //   }

// //   @Override
// //   public String visitGroupingExpr(Expr.Grouping expr) {
// //     return parenthesize("group", expr.expression);
// //   }

// //   @Override
// //   public String visitLiteralExpr(Expr.Literal expr) {
// //     if (expr.value == null) return "nil";
// //     return expr.value.toString();
// //   }

// //   @Override
// //   public String visitFlowExpr(Expr.Flow expr) {
// //     if (expr.mean == null && expr.variance == null && expr.magnitude == null) return "broken flow was parsed";
// //     return "[" + expr.mean.toString() + "~" + expr.variance.toString() + "]@" + expr.magnitude.toString();
// //   }

// //   @Override
// //   public String visitUnaryExpr(Expr.Unary expr) {
// //     return parenthesize(expr.operator.lexeme, expr.right);
// //   }

// //   private String parenthesize(String name, Expr... exprs) {
// //     StringBuilder builder = new StringBuilder();

// //     builder.append("(").append(name);
// //     for (Expr expr : exprs) {
// //       builder.append(" ");
// //       builder.append(expr.accept(this));
// //     }
// //     builder.append(")");

// //     return builder.toString();
// //   }


// // }

// package DamSystem;

// class AstPrinter implements Expr.Visitor<String> {
//   String print(Expr expr) {
//     return expr.accept(this);
//   }

//   @Override
//   public String visitAssignExpr(Expr.Assign expr) {
//     return parenthesize2("=", expr.name.lexeme, expr.value);
//   }

//   @Override
//   public String visitBinaryExpr(Expr.Binary expr) {
//     return parenthesize(expr.operator.lexeme, expr.left, expr.right);
//   }

//   @Override
//   public String visitGroupingExpr(Expr.Grouping expr) {
//     return parenthesize("group", expr.expression);
//   }

//   @Override
//   public String visitLiteralExpr(Expr.Literal expr) {
//     if (expr.value == null) return "nil";
//     return expr.value.toString();
//   }

//   @Override
//   public String visitFlowExpr(Expr.Flow expr) {
//     if (expr.mean == null && expr.variance == null && expr.magnitude == null) return "broken flow was parsed";
//     return "[" + expr.mean.toString() + "~" + expr.variance.toString() + "]@" + expr.magnitude.toString();
//   }

//   @Override
//   public String visitUnaryExpr(Expr.Unary expr) {
//     return parenthesize(expr.operator.lexeme, expr.right);
//   }

//   @Override
//   public String visitVariableExpr(Expr.Variable expr) {
//     return expr.name.lexeme;
//   }
//   @Override
//   public String visitLogicalExpr(Expr.Logical expr) {
//     return parenthesize(expr.operator.lexeme, expr.left, expr.right);
//   }
  

//   private String parenthesize(String name, Expr... exprs) {
//     StringBuilder builder = new StringBuilder();

//     builder.append("(").append(name);
//     for (Expr expr : exprs) {
//       builder.append(" ");
//       builder.append(expr.accept(this));
//     }
//     builder.append(")");

//     return builder.toString();
//   }

  
//   private String parenthesize2(String name, Object... parts) {
//     StringBuilder builder = new StringBuilder();

//     builder.append("(").append(name);
//     for (Object part : parts) {
//       builder.append(" ");
//       if (part instanceof Expr) {
//         builder.append(((Expr) part).accept(this));
//       } else if (part instanceof Token) {
//         builder.append(((Token) part).lexeme);
//       } else {
//         builder.append(part);
//       }
//     }
//     builder.append(")");

//     return builder.toString();
//   }
// }
package DamSystem;

class AstPrinter implements Expr.Visitor<String> {
  String print(Expr expr) {
    return expr.accept(this);
  }

  @Override
  public String visitBinaryExpr(Expr.Binary expr) {
    return parenthesize(expr.operator.lexeme, expr.left, expr.right);
  }

  @Override
  public String visitGroupingExpr(Expr.Grouping expr) {
    return parenthesize("group", expr.expression);
  }

  @Override
  public String visitLiteralExpr(Expr.Literal expr) {
    if (expr.value == null) return "nil";
    return expr.value.toString();
  }

  @Override
  public String visitFlowExpr(Expr.Flow expr) {
    if (expr.mean == null && expr.variance == null && expr.magnitude == null) return "broken flow was parsed";
    return "[" + expr.mean.toString() + "~" + expr.variance.toString() + "]@" + expr.magnitude.toString();
  }

  @Override
  public String visitUnaryExpr(Expr.Unary expr) {
    return parenthesize(expr.operator.lexeme, expr.right);
  }

  @Override
  public String visitAssignExpr(Expr.Assign expr) {
    return parenthesize2("=", expr.name.lexeme, expr.value);
  }

  @Override
  public String visitVariableExpr(Expr.Variable expr) {
    return expr.name.lexeme;
  }

  @Override
  public String visitLogicalExpr(Expr.Logical expr) {
    return parenthesize(expr.operator.lexeme, expr.left, expr.right);
  }

  /* --------------------------------------------------------------
     New method for chapter 10: print function calls
     -------------------------------------------------------------- */
  @Override
  public String visitCallExpr(Expr.Call expr) {
    StringBuilder builder = new StringBuilder();
    builder.append("(call ").append(expr.callee.accept(this));
    for (Expr arg : expr.arguments) {
      builder.append(" ").append(arg.accept(this));
    }
    builder.append(")");
    return builder.toString();
  }

  private String parenthesize(String name, Expr... exprs) {
    StringBuilder builder = new StringBuilder();

    builder.append("(").append(name);
    for (Expr expr : exprs) {
      builder.append(" ");
      builder.append(expr.accept(this));
    }
    builder.append(")");

    return builder.toString();
  }

  // Helper for mixed Expr and non-Expr (e.g., token lexeme) in assign
  private String parenthesize2(String name, Object... parts) {
    StringBuilder builder = new StringBuilder();
    builder.append("(").append(name);
    for (Object part : parts) {
      builder.append(" ");
      if (part instanceof Expr) {
        builder.append(((Expr) part).accept(this));
      } else {
        builder.append(part);
      }
    }
    builder.append(")");
    return builder.toString();
  }
}