package com.hp.hpl.sparta.xpath;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;

public class ExprFactory {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static BooleanExpr createExpr(XPath xPath, SimpleStreamTokenizer simpleStreamTokenizer) throws XPathException, IOException {
        int parseInt;
        int parseInt2;
        int i = simpleStreamTokenizer.ttype;
        if (i == -3) {
            if (simpleStreamTokenizer.sval.equals("text")) {
                if (simpleStreamTokenizer.nextToken() == 40) {
                    if (simpleStreamTokenizer.nextToken() == 41) {
                        int nextToken = simpleStreamTokenizer.nextToken();
                        if (nextToken != 33) {
                            if (nextToken != 61) {
                                return TextExistsExpr.INSTANCE;
                            }
                            simpleStreamTokenizer.nextToken();
                            if (simpleStreamTokenizer.ttype == 34 || simpleStreamTokenizer.ttype == 39) {
                                String str = simpleStreamTokenizer.sval;
                                simpleStreamTokenizer.nextToken();
                                return new TextEqualsExpr(str);
                            }
                            throw new XPathException(xPath, "right hand side of equals", simpleStreamTokenizer, "quoted string");
                        }
                        simpleStreamTokenizer.nextToken();
                        if (simpleStreamTokenizer.ttype == 61) {
                            simpleStreamTokenizer.nextToken();
                            if (simpleStreamTokenizer.ttype == 34 || simpleStreamTokenizer.ttype == 39) {
                                String str2 = simpleStreamTokenizer.sval;
                                simpleStreamTokenizer.nextToken();
                                return new TextNotEqualsExpr(str2);
                            }
                            throw new XPathException(xPath, "right hand side of !=", simpleStreamTokenizer, "quoted string");
                        }
                        throw new XPathException(xPath, "after !", simpleStreamTokenizer, ContainerUtils.KEY_VALUE_DELIMITER);
                    }
                    throw new XPathException(xPath, "after text(", simpleStreamTokenizer, ")");
                }
                throw new XPathException(xPath, "after text", simpleStreamTokenizer, "(");
            }
            throw new XPathException(xPath, "at beginning of expression", simpleStreamTokenizer, "text()");
        } else if (i == -2) {
            int i2 = simpleStreamTokenizer.nval;
            simpleStreamTokenizer.nextToken();
            return new PositionEqualsExpr(i2);
        } else if (i == 64) {
            if (simpleStreamTokenizer.nextToken() == -3) {
                String str3 = simpleStreamTokenizer.sval;
                int nextToken2 = simpleStreamTokenizer.nextToken();
                if (nextToken2 == 33) {
                    simpleStreamTokenizer.nextToken();
                    if (simpleStreamTokenizer.ttype == 61) {
                        simpleStreamTokenizer.nextToken();
                        if (simpleStreamTokenizer.ttype == 34 || simpleStreamTokenizer.ttype == 39) {
                            String str4 = simpleStreamTokenizer.sval;
                            simpleStreamTokenizer.nextToken();
                            return new AttrNotEqualsExpr(str3, str4);
                        }
                        throw new XPathException(xPath, "right hand side of !=", simpleStreamTokenizer, "quoted string");
                    }
                    throw new XPathException(xPath, "after !", simpleStreamTokenizer, ContainerUtils.KEY_VALUE_DELIMITER);
                }
                switch (nextToken2) {
                    case 60:
                        simpleStreamTokenizer.nextToken();
                        if (simpleStreamTokenizer.ttype == 34 || simpleStreamTokenizer.ttype == 39) {
                            parseInt = Integer.parseInt(simpleStreamTokenizer.sval);
                        } else if (simpleStreamTokenizer.ttype != -2) {
                            throw new XPathException(xPath, "right hand side of less-than", simpleStreamTokenizer, "quoted string or number");
                        } else {
                            parseInt = simpleStreamTokenizer.nval;
                        }
                        simpleStreamTokenizer.nextToken();
                        return new AttrLessExpr(str3, parseInt);
                    case 61:
                        simpleStreamTokenizer.nextToken();
                        if (simpleStreamTokenizer.ttype == 34 || simpleStreamTokenizer.ttype == 39) {
                            String str5 = simpleStreamTokenizer.sval;
                            simpleStreamTokenizer.nextToken();
                            return new AttrEqualsExpr(str3, str5);
                        }
                        throw new XPathException(xPath, "right hand side of equals", simpleStreamTokenizer, "quoted string");
                    case 62:
                        simpleStreamTokenizer.nextToken();
                        if (simpleStreamTokenizer.ttype == 34 || simpleStreamTokenizer.ttype == 39) {
                            parseInt2 = Integer.parseInt(simpleStreamTokenizer.sval);
                        } else if (simpleStreamTokenizer.ttype != -2) {
                            throw new XPathException(xPath, "right hand side of greater-than", simpleStreamTokenizer, "quoted string or number");
                        } else {
                            parseInt2 = simpleStreamTokenizer.nval;
                        }
                        simpleStreamTokenizer.nextToken();
                        return new AttrGreaterExpr(str3, parseInt2);
                    default:
                        return new AttrExistsExpr(str3);
                }
            }
            throw new XPathException(xPath, "after @", simpleStreamTokenizer, "name");
        } else {
            throw new XPathException(xPath, "at beginning of expression", simpleStreamTokenizer, "@, number, or text()");
        }
    }
}